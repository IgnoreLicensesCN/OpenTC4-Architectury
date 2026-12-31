package thaumcraft.api.aspects.aspectlists;

import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.network.chat.Component;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.baseimpl.centivis.LinkedHashCentiVisList;

import java.math.RoundingMode;
import java.text.DecimalFormat;

import static thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem.CENTIVIS_MULTIPLIER;

//you can see that i didn't make Asp PrimalAspect,maybe someone wants special cases.Remember TODO:Render as many aspects as possible in some rules in workbench
public interface CentiVisList<Asp extends Aspect> extends AspectList<Asp> {//just mark we are using centiVis
    Codec<CentiVisList<Aspect>> CODEC = Codec.unboundedMap(Aspects.CODEC, Codec.INT).xmap(
            aspectIntegerMap -> {
                LinkedHashCentiVisList<Aspect> list = new LinkedHashCentiVisList<>();
                aspectIntegerMap.forEach(list::addAll);
                return list;
            },
            list -> {
                Object2IntMap<Aspect> map = new Object2IntLinkedOpenHashMap<>();
                for (var pair:list){
                    map.put(pair.left(),pair.rightInt());
                }
                return map;
            }
    );
//    public static CentiVisList<Aspect> of(ItemStack stack) {
//        var result = new CentiVisList<>();
//        AspectList<Aspect> temp = ThaumcraftApiHelper.getObjectAspects(stack);
//        if (temp!=null) {
//            for (Aspect tag : temp.getAspectTypes()) {
//                result.addAll(tag, temp.getAmount(tag));
//            }
//        }
//        return result;
//    }
//    public CentiVisList() {
//        super();
//    }
//    public CentiVisList(AspectList<Asp> aspects) {
//        super(aspects);
//    }
//    public CentiVisList(Map<Asp, Integer> aspects) {
//        super(aspects);
//    }
//    public CentiVisList(Object2IntMap<Asp> aspects) {
//        super(aspects);
//    }
//    protected CentiVisList(Object2IntLinkedOpenHashMap<Asp> aspects) {
//        super(aspects);
//    }
//    public CentiVisList(int capacity, float loadFactor) {
//        super(capacity, loadFactor);
//    }
//    public CentiVisList(Asp aspect,int value){
//        super(aspect,value);
//    }



    static <Asp extends Aspect> CentiVisList<Asp> fromAspectVisList(AspectList<Asp> aspects) {
        if (aspects instanceof CentiVisList<Asp> centiVisList){
            return centiVisList;
        }
        Object2IntLinkedOpenHashMap<Asp> centiVisCapacity = new Object2IntLinkedOpenHashMap<>(aspects.size());
        for (var pair:aspects){
            var key = pair.left();
            var value = pair.rightInt();
            centiVisCapacity.put(key, value*CENTIVIS_MULTIPLIER);
        }
        return new LinkedHashCentiVisList<>(centiVisCapacity);
    }

    DecimalFormat FORMAT_RULE = new DecimalFormat("0.##");
    @Override
    default Component getAspectsToDisplay() {
        var result = Component.empty();
        FORMAT_RULE.setRoundingMode(RoundingMode.HALF_UP);
        for (var pair:this){
            var aspect = pair.left();
            var amount = pair.rightInt();
            result.append(aspect.getImageComponentWithMark(FORMAT_RULE.format(amount/100.)));
        }
        return result;
    }
}
