package com.textbasedgame.items.handItems;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;

import com.textbasedgame.Moves.*;
import com.textbasedgame.items.genericItems.*;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.util.pair;

public class hydraHead extends holdables {
    public static final Set<String> tags = new HashSet<>(Arrays.asList("Intelligence", "Boss Item", "Ranged", "Flame", "Impaling", "Magic"));
    private int damage;

    public hydraHead(){
        setMoveList(new ArrayList<>(Arrays.asList(new hydraHeadMove(), new Beam())));
        buffs.add(new pair<>(buffTypes.INTELLIGENCE, 3));
        setDMGType(damageTypes.INTELLIGENCE);
        setName("Hydra Head");
        setPrice(100);
        setQuality(Quality.values()[5]);
        damage = (int)(createDamage()*1.2);
    }

    
    public int getItemDamage() {
        return damage;
    }

    public String getAttackString(){
        return "breathe fire";
    }

    protected Set<String> getTagsSet() {
        return tags;
    }
    @Override
    public void printInfo() {}


    class hydraHeadMove extends Move{
        public hydraHeadMove(){
            super(MoveType.STATUS, StatusType.FIRE);
            setName("Scorching Breath");
            setBasePower(15);
            setDescription("Uses your found hydra head to breathe fire at your opponent, dealing some damage and inflicting the FIRE status effect.");
            this.tags = new HashSet<>(Arrays.asList("Fire", "Ranged", "Magic", "Status"));
        }
    }
}
