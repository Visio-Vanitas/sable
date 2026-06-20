package dev.ryanhcode.sable.api.physics.constraint;

import org.joml.Quaterniondc;
import org.joml.Vector3dc;

/**
 * A compatibility alias for the root package free constraint API used by newer Simulated builds.
 *
 * @param pos1 the first constraint anchor position.
 * @param pos2 the second constraint anchor position.
 * @param orientation the local orientation of the second body from the first.
 */
public record FreeConstraintConfiguration(Vector3dc pos1, Vector3dc pos2, Quaterniondc orientation) implements PhysicsConstraintConfiguration<FreeConstraintHandle> {

}
