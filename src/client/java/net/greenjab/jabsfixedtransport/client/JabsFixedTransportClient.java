package net.greenjab.jabsfixedtransport.client;

import net.fabricmc.api.ClientModInitializer;
import net.greenjab.jabsfixedtransport.client.models.CustomModelLayers;
import net.minecraft.network.chat.Component;

public class JabsFixedTransportClient implements ClientModInitializer {

    public static Component locatorBarName = Component.empty();

    @Override
    public void onInitializeClient() {
        ClientSyncHandler.init();
        CustomModelLayers.onRegisterLayers();
    }
}
