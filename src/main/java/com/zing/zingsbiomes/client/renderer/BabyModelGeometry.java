package com.zing.zingsbiomes.client.renderer;

import java.util.List;
import java.util.function.Function;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;

public final class BabyModelGeometry {
	private static final List<String> HEAD_PARTS = List.of("head", "Head", "head_main", "head1", "head2", "Head1", "Head2");
	private static final List<String> BODY_PARTS = List.of("body", "Body", "torso", "Torso", "body_main");
	private static final List<String> LEG_PARTS = List.of("leg1", "leg2", "leg3", "leg4", "left_leg", "right_leg", "front_left_leg", "front_right_leg",
			"back_left_leg", "back_right_leg", "leftFrontLeg", "rightFrontLeg", "leftBackLeg", "rightBackLeg");

	private BabyModelGeometry() {
	}

	public static <M extends EntityModel<?>> M makeBaby(M model) {
		Function<String, ModelPart> lookup = model.root().createPartLookup();
		scaleParts(lookup, HEAD_PARTS, 1.25f, 1.25f, 1.25f);
		scaleParts(lookup, BODY_PARTS, 0.88f, 0.9f, 0.88f);
		scaleParts(lookup, LEG_PARTS, 0.9f, 0.72f, 0.9f);
		return model;
	}

	private static void scaleParts(Function<String, ModelPart> lookup, List<String> names, float x, float y, float z) {
		for (String name : names) {
			ModelPart part = lookup.apply(name);
			if (part == null)
				continue;
			part.xScale *= x;
			part.yScale *= y;
			part.zScale *= z;
			part.setInitialPose(part.storePose());
		}
	}
}
