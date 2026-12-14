package com.example.carmod.client;

import com.example.carmod.ModEntities;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class CarModClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		EntityModelLayerRegistry.registerModelLayer(CarModel.LAYER, CarModel::createBodyLayer);
		EntityModelLayerRegistry.registerModelLayer(HypercarModel.LAYER, HypercarModel::createBodyLayer);
		EntityRendererRegistry.register(ModEntities.CAR, CarRenderer::new);
	}
}
