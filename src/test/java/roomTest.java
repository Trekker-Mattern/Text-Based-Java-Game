import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;

import com.textbasedgame.GUI.pictureLoader.imageIDs;
import com.textbasedgame.items.consumableItems.genericPotion;
import com.textbasedgame.items.genericItems.keyItem;
import com.textbasedgame.items.keyItems.potionsBag;
import com.textbasedgame.items.keyItems.potionsBag.potionHerbs;
import com.textbasedgame.playerFiles.GameProgress;
import com.textbasedgame.playerFiles.player;
import com.textbasedgame.playerFiles.PlayerBuffs.buffTypes;
import com.textbasedgame.util.GameProgressWrapper;
import com.textbasedgame.util.triple;
import com.textbasedgame.world.roomFactory;
import com.textbasedgame.world.rooms.Room;
import com.textbasedgame.world.rooms.cauldronRoom;

public class roomTest {
    private ArrayList<keyItem> originalKeyItems;
    private GameProgress originalGameProgress;
    private int originalMaxHealth;

    @BeforeEach
    public void setUpCauldronRoomState() {
        originalKeyItems = new ArrayList<>(player.keyItemInventory);
        originalGameProgress = GameProgressWrapper.gameProgress;
        originalMaxHealth = player.getMaxHealth();

        player.keyItemInventory.clear();
        GameProgressWrapper.setGameProgress(new GameProgress());
        player.setMaxHealth(120);
    }

    @AfterEach
    public void restoreCauldronRoomState() {
        player.keyItemInventory.clear();
        player.keyItemInventory.addAll(originalKeyItems);
        GameProgressWrapper.setGameProgress(originalGameProgress);
        player.setMaxHealth(originalMaxHealth);
    }

    @Test
    public void testRoomCreation() {
        System.out.println("Testing room creation...");
        roomFactory.setSeed(12345); // Set a seed for reproducibility (Also creates seeded random)
        Room testRoom = roomFactory.getNextRoom();
        assertNotNull(testRoom, "Room should not be null");
    }

    @Test
    public void testCauldronRoomCreation() {
        Room room = roomFactory.getCauldronRoom();
        assertInstanceOf(cauldronRoom.class, room);
    }

    @Test
    public void testCauldronRoomID() {
        assertEquals(imageIDs.CAULDRON, new cauldronRoom().getRoomID());
    }

    @Test
    public void testPlayerHasPotionBag() throws ReflectiveOperationException {
        cauldronRoom room = new cauldronRoom();

        assertFalse((boolean) invokePrivate(room, "playerHasPotionBag", new Class<?>[0]));

        player.keyItemInventory.add(new potionsBag());
        assertTrue((boolean) invokePrivate(room, "playerHasPotionBag", new Class<?>[0]));

        player.keyItemInventory.clear();
        GameProgressWrapper.gameProgress.potionBagUnlocked = true;
        assertTrue((boolean) invokePrivate(room, "playerHasPotionBag", new Class<?>[0]));
    }

    @Test
    public void testPutHerbIntoPotionAppliesRecipesAndAdjustsExistingBuffs()
            throws ReflectiveOperationException {
        assertHerbRecipe(potionHerbs.Peppermint, buffTypes.HEALTH_REGENERATION, 10, 6, 7);
        assertHerbRecipe(potionHerbs.Dogwood, buffTypes.ARMOR, 4, 4, 9);
        assertHerbRecipe(potionHerbs.EntBranch, buffTypes.STRENGTH, 2, 4, 8);
        assertHerbRecipe(potionHerbs.Honeysuckle, buffTypes.AGILITY, 3, 5, 9);
        assertHerbRecipe(potionHerbs.Ivy, buffTypes.INTELLIGENCE, 2, 4, 8);
        assertHerbRecipe(potionHerbs.LemonGrass, buffTypes.HEALTH_REGENERATION, 3, 12, 10);
        assertHerbRecipe(potionHerbs.Mushroom, null, 0, 0, 14);
        assertHerbRecipe(potionHerbs.Sage, null, 0, 0, 16);
        assertHerbRecipe(potionHerbs.ToadsFoot, null, 0, 0, 12);
    }

    @Test
    public void testChangePotionBuffTimeChangesEveryBuffDuration() throws ReflectiveOperationException {
        genericPotion potion = new genericPotion("Test Potion");
        potion.addBuff(buffTypes.STRENGTH, 2, 5);
        potion.addBuff(buffTypes.ARMOR, 3, 8);

        invokePrivate(new cauldronRoom(), "changePotionBuffTime",
                new Class<?>[] { genericPotion.class, int.class }, potion, -2);

        assertEquals(3, potion.getBuffsAsList().get(0).third);
        assertEquals(6, potion.getBuffsAsList().get(1).third);
    }

    private void assertHerbRecipe(potionHerbs herb, buffTypes addedBuff, int strength,
            int duration, int expectedExistingBuffDuration) throws ReflectiveOperationException {
        genericPotion potion = new genericPotion("Test Potion");
        potion.addBuff(buffTypes.STRENGTH, 1, 10);

        invokePrivate(new cauldronRoom(), "putHerbIntoPotion",
                new Class<?>[] { genericPotion.class, potionHerbs.class }, potion, herb);

        assertEquals(Arrays.asList(herb), potion.getHerbList());
        assertEquals(expectedExistingBuffDuration, potion.getBuffsAsList().get(0).third);
        if (addedBuff == null) {
            assertEquals(1, potion.getBuffsAsList().size());
        } else {
            triple<buffTypes, Integer, Integer> recipeBuff = potion.getBuffsAsList().get(1);
            assertEquals(addedBuff, recipeBuff.first);
            assertEquals(strength, recipeBuff.second);
            assertEquals(duration, recipeBuff.third);
        }
    }

    private Object invokePrivate(Object target, String methodName, Class<?>[] parameterTypes,
            Object... arguments) throws ReflectiveOperationException {
        Method method = cauldronRoom.class.getDeclaredMethod(methodName, parameterTypes);
        method.setAccessible(true);
        return method.invoke(target, arguments);
    }
}
