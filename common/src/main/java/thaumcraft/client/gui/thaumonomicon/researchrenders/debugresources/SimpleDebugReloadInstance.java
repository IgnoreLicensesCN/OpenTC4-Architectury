package thaumcraft.client.gui.thaumonomicon.researchrenders.debugresources;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import net.minecraft.Util;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ProfiledReloadInstance;
import net.minecraft.server.packs.resources.ReloadInstance;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.Unit;
import net.minecraft.util.profiling.InactiveProfiler;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

public class SimpleDebugReloadInstance<S> implements ReloadInstance {
    private static final int PREPARATION_PROGRESS_WEIGHT = 2;
    private static final int EXTRA_RELOAD_PROGRESS_WEIGHT = 2;
    private static final int LISTENER_PROGRESS_WEIGHT = 1;
    protected final CompletableFuture<Unit> allPreparations = new CompletableFuture();
    protected CompletableFuture<List<S>> allDone;
    final Set<PreparableReloadListener> preparingListeners;
    private final int listenerCount;
    private int startedReloads;
    private int finishedReloads;
    private final AtomicInteger startedTaskCounter = new AtomicInteger();
    private final AtomicInteger doneTaskCounter = new AtomicInteger();

    public static SimpleDebugReloadInstance<Void> of(
            ResourceManager resourceManager,
            List<PreparableReloadListener> list,
            Executor executor,
            Executor executor2,
            CompletableFuture<Unit> completableFuture
    ) {
        return new SimpleDebugReloadInstance<>(
                executor,
                executor2,
                resourceManager,
                list,
                (preparationBarrier, resourceManagerx, preparableReloadListener, executor2x, executor3) -> preparableReloadListener.reload(
                        preparationBarrier,
                        resourceManagerx,
                        InactiveProfiler.INSTANCE,
                        InactiveProfiler.INSTANCE,
                        executor,
                        executor3
                ),
                completableFuture
        );
    }

    protected SimpleDebugReloadInstance(
            Executor executor,
            Executor executor2,
            ResourceManager resourceManager,
            List<PreparableReloadListener> list,
            SimpleDebugReloadInstance.StateFactory<S> stateFactory,
            CompletableFuture<Unit> completableFuture
    ) {
        this.listenerCount = list.size();
        this.startedTaskCounter.incrementAndGet();
        completableFuture.thenRun(this.doneTaskCounter::incrementAndGet);
        List<CompletableFuture<S>> list2 = Lists.newArrayList();
        CompletableFuture<?> completableFuture2 = completableFuture;
        this.preparingListeners = Sets.newHashSet(list);

        for (final PreparableReloadListener preparableReloadListener : list) {
            final CompletableFuture<?> completableFuture3 = completableFuture2;
            CompletableFuture<S> completableFuture4 = stateFactory.create(
                    new PreparableReloadListener.PreparationBarrier() {
                        @Override
                        public <T> CompletableFuture<T> wait(T object) {
                            executor2.execute(() -> {
                                SimpleDebugReloadInstance.this.preparingListeners.remove(
                                        preparableReloadListener);
                                if (SimpleDebugReloadInstance.this.preparingListeners.isEmpty()) {
                                    SimpleDebugReloadInstance.this.allPreparations.complete(Unit.INSTANCE);
                                }
                            });
                            return SimpleDebugReloadInstance.this.allPreparations.thenCombine(
                                    completableFuture3,
                                    (unit, object2) -> object
                            );
                        }
                    }, resourceManager, preparableReloadListener, runnable -> {
                        this.startedTaskCounter.incrementAndGet();
                        executor.execute(() -> {
                            runnable.run();
                            this.doneTaskCounter.incrementAndGet();
                        });
                    }, runnable -> {
                        this.startedReloads++;
                        executor2.execute(() -> {
                            runnable.run();
                            this.finishedReloads++;
                        });
                    }
            );
            list2.add(completableFuture4);
            completableFuture2 = completableFuture4;
        }

        this.allDone = Util.sequenceFailFast(list2);
    }

    @Override
    public CompletableFuture<?> done() {
        return this.allDone;
    }

    @Override
    public float getActualProgress() {
        int i = this.listenerCount - this.preparingListeners.size();
        float f = this.doneTaskCounter.get() * 2 + this.finishedReloads * 2 + i;
        float g =
                this.startedTaskCounter.get() * 2 + this.startedReloads * 2 + this.listenerCount;
        return f / g;
    }

    public static ReloadInstance create(
            ResourceManager resourceManager,
            List<PreparableReloadListener> list,
            Executor executor,
            Executor executor2,
            CompletableFuture<Unit> completableFuture,
            boolean bl
    ) {
        return bl
                ? new ProfiledReloadInstance(
                resourceManager,
                list,
                executor,
                executor2,
                completableFuture
        )
                : of(resourceManager, list, executor, executor2, completableFuture);
    }

    protected interface StateFactory<S> {
        CompletableFuture<S> create(
                PreparableReloadListener.PreparationBarrier preparationBarrier,
                ResourceManager resourceManager,
                PreparableReloadListener preparableReloadListener,
                Executor executor,
                Executor executor2
        );
    }
}