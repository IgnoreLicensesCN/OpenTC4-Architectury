package thaumcraft.api.aspects;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.chatcomponent.componentcontent.AspectChatComponent;
import com.linearity.opentc4.chatcomponent.componentcontent.AspectWithMarkChatComponent;
import com.linearity.opentc4.chatcomponent.componentcontent.StyleAttachedChatComponent;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;
import thaumcraft.api.research.ResearchAndScannedInfo;

import static thaumcraft.api.aspects.Aspects.ASPECT_READ_PALETTE;
import static thaumcraft.api.aspects.Aspects.ASPECT_WRITE_PALETTE;

public abstract class Aspect {

	public final @NotNull AspectResourceLocation aspectKey;
	public final @RGBColor int color;
	public final int blend;
	private final Int2ObjectMap<UnmodifiableAspectList<Aspect>> unmodifiableSingleKey = new Int2ObjectOpenHashMap<>();
	private final Int2ObjectMap<UnmodifiableCentiVisList<Aspect>> unmodifiableCentiVisSingleKey = new Int2ObjectOpenHashMap<>();
	private final int hash;

	public UnmodifiableCentiVisList<Aspect> getAsCentiVisListWithAmount(int amount){
		var got = unmodifiableCentiVisSingleKey.get(amount);
		if (got == null){
			got = UnmodifiableCentiVisList.forInstance(this, amount);
			unmodifiableCentiVisSingleKey.put(amount, got);
		}
		return got;
	}
	public UnmodifiableAspectList<Aspect> getAsAspectListWithAmount(int amount){
		var got = unmodifiableSingleKey.get(amount);
		if (got == null){
			got = UnmodifiableAspectList.forInstance(this, amount);
			unmodifiableSingleKey.put(amount, got);
		}
		return got;
	}
	/**
	 * Use this constructor to opentc4$register your own aspects.
	 * @param aspectKey the key that will be used to reference this aspect, as well as its latin display name
	 * @param color color to display the tag in
	 * @param blend GL11 blendmode (1 or 771). Used for rendering nodes. Default is 1
	 */
	public Aspect(
			@NotNull AspectResourceLocation aspectKey,
			@RGBColor int color,
			int blend
	) {
		if (Aspects.ALL_ASPECTS.containsKey(aspectKey)) throw new IllegalArgumentException(aspectKey +" already registered!");
		this.aspectKey = aspectKey;
		this.color = color;
		this.blend = blend;
		Aspects.ALL_ASPECTS.put(aspectKey, this);
		this.hash = Aspects.ALL_ASPECTS.size();//all aspect with same key should be same
		//keep hash unique,we need this to encode and decode
		ASPECT_WRITE_PALETTE.put(aspectKey,hash);
		ASPECT_READ_PALETTE.put(hash,aspectKey);
	}
	@SuppressWarnings("unused")
	//CONSTRUCTOR FOR EMPTY
    Aspect(
            @NotNull AspectResourceLocation aspectKey,
            @RGBColor int color,
            int blend,
            boolean noRegisterArg
    ) {
		this.aspectKey = aspectKey;
		this.color = color;
		this.blend = blend;
		this.hash = 0;
	}

	public static final Aspect EMPTY = new Aspect(
			AspectResourceLocation.of("",""),
			0x000000,
			1,
			true) {
		@Override
		public boolean isEmpty() {
			return true;
		}

		@Override
		public Component getName() {
			return Component.translatable("aspect.thaumcraft.empty");
		}
	};
	public static final Aspect UNKNOWN = new Aspect(
			AspectResourceLocation.of(OpenTC4.MOD_ID,"_unknown"),
			0x000000,
			1,
			true) {
		@Override
		public boolean isEmpty() {
			return true;
		}
		@Override
		public Component getName() {
			return Component.translatable("aspect.thaumcraft.unknown");
		}
	};
	
	/**
	 * Shortcut constructor I use for the default aspects - you shouldn't be using this.
	 */
	public Aspect(AspectResourceLocation aspectKey, @RGBColor int color) {
		this(aspectKey,color,1);
	}

	public @RGBColor int getColor() {
		return color;
	}

	protected Component name;
	public Component getName() {
		if (name == null) {
			name = Component.translatable("aspect."+aspectKey.getNamespace()+"."+aspectKey.getPath());
		}
		return name;
	}
	protected Component nameColored;
	public Component getNameColored() {
		if (nameColored == null) {
			nameColored = getName().copy().withStyle(style -> style.withColor(color));
		}
		return nameColored;
	}
	protected String nameString;
	public String getNameString() {
		if (nameString == null) {
			nameString = getName().getString();
		}
		return nameString;
	}
	protected Component localizedDescription;
	public Component getLocalizedDescription() {
		if (localizedDescription == null) {
			localizedDescription = Component.translatable("aspect."+aspectKey.getNamespace()+".helper."+aspectKey.getPath());
		}
		return localizedDescription;
	}
	protected Component imageComponent;
	protected StyleAttachedChatComponent  componentContents;
	public StyleAttachedChatComponent getComponentContents() {
		if (componentContents == null) {
			componentContents = new AspectChatComponent(this.aspectKey);
		}
		return componentContents;
	}
	public StyleAttachedChatComponent getComponentContentsWithMark(String mark) {
		return new AspectWithMarkChatComponent(this.aspectKey, mark);
	}
	public Component getImageComponent(){
		if (imageComponent == null) {
			imageComponent = MutableComponent.create(getComponentContents()).withStyle(componentContents.getStyle());
		}
		return imageComponent;
	}
	public Component getImageComponentWithMark(String mark) {
		var usingComponent = getComponentContentsWithMark(mark);
		return MutableComponent.create(usingComponent).withStyle(usingComponent.getStyle());
	}
	
	public @NotNull AspectResourceLocation getAspectKey() {
		return aspectKey;
	}

	public boolean isEmpty() {
		return false;
	}

	@Nullable
	public static Aspect getAspect(AspectResourceLocation tag) {
		return Aspects.ALL_ASPECTS.get(tag);
	}

	private Component latinName = null;
	private String latinNameString = null;
	public String getLatinNameString(){
		if (latinNameString == null) {
			latinNameString = StringUtils.capitalize(getAspectKey().getPath());
		}
		return latinNameString;
	}
	public Component getLatinName(){
		if (latinName == null){
			latinName = Component.literal(getLatinNameString());
		}
		return latinName;
	}

	private Component latinNameColored = null;
	public Component getLatinNameColored(){
		if (latinNameColored == null){
			latinNameColored = getLatinName().copy().withStyle(getNameColored().getStyle());
		}
		return latinNameColored;
	}


	@Override
	public String toString() {
		return aspectKey.toString();
	}

//	@Override
//	public boolean equals(Object o) {
//        return this == o;
//	}

	@Override
	public int hashCode() {
		return hash;
	}

	public boolean hasDiscoveredBy(LivingEntity living) {
		var info = ResearchAndScannedInfo.getFromLiving(living);
		return info != null && info.hasResearchAspect(this);
	}

	public static final Component UNKNOWN_ASPECT_COMPONENT = Component.translatable("aspect.thaumcraft.unknown");
	public Component getNameFor(LivingEntity living){
		if (!hasDiscoveredBy(living)) {
			return UNKNOWN_ASPECT_COMPONENT;
		}
		return getNameColored();
	}

	public Component getLatinNameColoredFor(LivingEntity living){
		if (!hasDiscoveredBy(living)) {
			return UNKNOWN_ASPECT_COMPONENT;
		}
		return getLatinNameColored();
	}

	private ResourceLocation textureLoc = null;
	public ResourceLocation getTextureLoc() {
		if (textureLoc == null) {
			textureLoc = new ResourceLocation(getAspectKey().getNamespace(), "textures/gui/aspects_colored/" + getAspectKey().getPath() + ".png");
		}
		return textureLoc;
	}
}
