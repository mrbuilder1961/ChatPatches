package obro1961.chatpatches.accessor;

import net.minecraft.client.multiplayer.chat.GuiMessage;
import obro1961.chatpatches.mixin.gui.ChatComponentMixin;

import java.util.List;

public interface ChatComponentAccess {
    /** {@link ChatComponentMixin#getGuiMessageIndex(double, double)} */
    int getGuiMessageIndex(double mouseX, double mouseY);

    /** {@link ChatComponentMixin#getEoEIndex(double, double)} */
    int getEoEIndex(double mouseX, double mouseY);

    /** {@link ChatComponentMixin#restoreMessages(List, boolean)} */
    void restoreMessages(List<GuiMessage> newestFirstMessages, boolean incremental);

    /** {@link ChatComponentMixin#removePendingTrimmedMessage(GuiMessage)} */
    boolean removePendingTrimmedMessage(GuiMessage message);

    /** {@link ChatComponentMixin#flushPendingTrimmedMessages()} */
    void flushPendingTrimmedMessages();

	// everything else is in the access widener now >:)
}