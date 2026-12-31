package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

public enum Alignment implements StringRepresentable {
    NONE("none"),
    START("start"),
    CENTER("center"),
    END("end");
    public static final Codec<Alignment> CODEC =
            StringRepresentable.fromEnum(Alignment::values);
    public final String represent;

    Alignment(String represent) {
        this.represent = represent;
    }

    @Override
    public @NotNull String getSerializedName() {
        return represent;
    }
}
