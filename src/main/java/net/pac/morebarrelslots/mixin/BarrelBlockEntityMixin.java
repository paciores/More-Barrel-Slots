package net.pac.morebarrelslots.mixin;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(BarrelBlockEntity.class) /* Tells the mod loader that this file modifies Minecraft's barrel behavior. // Registers this class with SpongePowered Mixin to patch BarrelBlockEntity's bytecode at runtime. */
public abstract class BarrelBlockEntityMixin { /* Holds all barrel changes in one place, without letting anything create a copy of this file directly. // Public abstract mixin class whose fields and methods get merged into BarrelBlockEntity rather than instantiated on its own. */
    private static final int BARREL_SLOTS = 54; /* Saves the new 54-slot size in one fixed place so it can be reused below without repeating the number. // Private static final int constant shared across all BarrelBlockEntity instances, used by getContainerSize and the constructor injection. */

    @Shadow /* Links into a variable that already exists inside Minecraft's barrel instead of making a new one. // Mixin @Shadow annotation that binds the field below to BarrelBlockEntity's existing private items field. */
    private NonNullList<ItemStack> items; /* The barrel's list of item slots, using empty stacks instead of null so the game doesn't crash. // Shadows BarrelBlockEntity.items (a NonNullList of ItemStacks) so moreBarrelSlots$resizeItems can replace it with a 54-slot list. */

    @Inject(method = "getContainerSize", at = @At("HEAD"), cancellable = true) /* Jumps in right at the start of the barrel's size check and lets the code below stop the original code from running. // Mixin @Inject targeting the HEAD of BarrelBlockEntity.getContainerSize() with cancellable = true so the injected method can return early. */
    private void moreBarrelSlots$getContainerSize(CallbackInfoReturnable<Integer> cir) { /* Method that runs when the game asks for the barrel's size, given a way to send back its own number. // Private void Mixin callback matching BarrelBlockEntity.getContainerSize() (no params), receiving CallbackInfoReturnable<Integer> cir to override its int return value. */
        cir.setReturnValue(BARREL_SLOTS); /* Tells the game the barrel has 54 slots and skips vanilla's default 27. // Calls cir.setReturnValue(BARREL_SLOTS) to cancel BarrelBlockEntity.getContainerSize() and immediately return 54 to callers like hoppers, comparators and loadAdditional(). */
    }

    @Inject(method = "<init>", at = @At("TAIL")) /* Runs code right after a new barrel finishes being created. // Mixin @Inject targeting the TAIL (end) of BarrelBlockEntity's constructor (<init>), right after vanilla sets items to 27 slots. */
    private void moreBarrelSlots$resizeItems(BlockPos pos, BlockState state, CallbackInfo ci) { /* The method that runs at the end of creating a barrel, taking the same position and block info that Minecraft's constructor uses. // Private void Mixin callback matching BarrelBlockEntity(BlockPos, BlockState), followed by CallbackInfo ci since constructors return nothing. */
        this.items = NonNullList.withSize(BARREL_SLOTS, ItemStack.EMPTY); /* Replaces the barrel's default 27-slot list with a new 54-slot list where every slot starts empty. // Reassigns the shadowed BarrelBlockEntity.items field via NonNullList.withSize(BARREL_SLOTS, ItemStack.EMPTY) so newly created barrels hold 54 slots. */
    }

    @Inject(method = "createMenu", at = @At("HEAD"), cancellable = true) /* Jumps in right as the barrel is about to open its menu screen and lets the code below replace the default one. // Mixin @Inject targeting the HEAD of BarrelBlockEntity.createMenu(int, Inventory) with cancellable = true to override vanilla's 3-row menu. */
    private void moreBarrelSlots$createMenu(int containerId, Inventory playerInventory, CallbackInfoReturnable<AbstractContainerMenu> cir) { /* The method that runs when a player opens a barrel, taking the window ID and player inventory plus a way to return a different menu. // Private void Mixin callback matching BarrelBlockEntity.createMenu(int, Inventory), with CallbackInfoReturnable<AbstractContainerMenu> cir to override the returned menu. */
        cir.setReturnValue(ChestMenu.sixRows(containerId, playerInventory, (BarrelBlockEntity) (Object) this)); /* Opens a 6-row chest menu linked to this barrel instead of the usual 3-row menu. // Calls cir.setReturnValue(...) with ChestMenu.sixRows(...) to skip vanilla's threeRows(), casting this through Object to BarrelBlockEntity (a Container). */
    }
}