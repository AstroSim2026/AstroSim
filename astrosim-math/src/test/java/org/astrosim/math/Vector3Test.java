package org.astrosim.math;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Vector3Test {
    @Test
    void shouldProvideZeroVectorConstant() {

        // Assert
        assertEquals(createVector(0.0, 0.0, 0.0), Vector3.ZERO);
    }

    @Test
    void shouldProvideUnitXVectorConstant() {

        // Assert
        assertEquals(createVector(1.0, 0.0, 0.0), Vector3.UNIT_X);
    }

    @Test
    void shouldProvideUnitYVectorConstant() {

        // Assert
        assertEquals(createVector(0.0, 1.0, 0.0), Vector3.UNIT_Y);
    }

    @Test
    void shouldProvideUnitZVectorConstant() {

        // Assert
        assertEquals(createVector(0.0, 0.0, 1.0), Vector3.UNIT_Z);
    }


    @Test
    void shouldExposeCoordinates() {
        Vector3 vector = new Vector3(1.0, 2.0, 3.0);
        assertEquals(1.0, vector.x());
        assertEquals(2.0, vector.y());
        assertEquals(3.0, vector.z());
    }

    @Test
    void shouldCompareEqualVectors() {
        Vector3 left = new Vector3(1.0, 2.0, 3.0);
        Vector3 right = new Vector3(1.0, 2.0, 3.0);
        assertEquals(left, right);
    }

    @Test
    void shouldAddVectors() {
        Vector3 left = new Vector3(1.0, 2.0, 3.0);
        Vector3 right = new Vector3(4.0, 5.0, 6.0);
        Vector3 result = left.add(right);
        assertEquals(new Vector3(5.0, 7.0, 9.0), result);
    }

    @Test
    void shouldSubtractVectors() {
        Vector3 left = new Vector3(5.0, 7.0, 9.0);
        Vector3 right = new Vector3(1.0, 2.0, 3.0);
        Vector3 result = left.subtract(right);
        assertEquals(new Vector3(4.0, 5.0, 6.0), result);
    }

    @Test
    void shouldNegateZeroVector() {

        // Arrange
        Vector3 vector = Vector3.ZERO;

        // Act
        Vector3 result = vector.negate();

        // Assert
        assertEquals(Vector3.ZERO, result);
    }

    @Test
    void shouldNegateUnitVectors() {

        assertEquals(createVector(-1.0, 0.0, 0.0), Vector3.UNIT_X.negate());
        assertEquals(createVector(0.0, -1.0, 0.0), Vector3.UNIT_Y.negate());
        assertEquals(createVector(0.0, 0.0, -1.0), Vector3.UNIT_Z.negate());
    }

    @Test
    void shouldNegateVector() {

        // Arrange
        Vector3 vector = createVector(2.0, -3.0, 5.0);

        // Act
        Vector3 result = vector.negate();

        // Assert
        assertEquals(createVector(-2.0, 3.0, -5.0), result);
    }

    @Test
    void shouldReturnOriginalVectorAfterDoubleNegation() {

        // Arrange
        Vector3 vector = createVector(2.0, -3.0, 5.0);

        // Act
        Vector3 result = vector.negate().negate();

        // Assert
        assertEquals(vector, result);
    }

    @Test
    void shouldRemainImmutable() {
        Vector3 original = new Vector3(1.0, 2.0, 3.0);
        Vector3 result = original.negate();
        assertEquals(new Vector3(1.0, 2.0, 3.0), original);
        assertNotSame(original, result);
    }

    @Test
    void shouldMultiplyByPositiveScalar() {

        // Arrange
        double x = 1.0;
        double y = 2.0;
        double z = 3.0;
        double scalar = 2.0;

        Vector3 vector = new Vector3(x, y, z);

        // Act
        Vector3 result = vector.multiply(scalar);

        // Assert
        assertEquals(x * scalar, result.x());
        assertEquals(y * scalar, result.y());
        assertEquals(z * scalar, result.z());
    }

    @Test
    void shouldMultiplyByNegativeScalar() {

        // Arrange
        double x = 1.0;
        double y = -2.0;
        double z = 3.0;
        double scalar = -4.0;

        Vector3 vector = new Vector3(x, y, z);

        // Act
        Vector3 result = vector.multiply(scalar);

        // Assert
        assertEquals(x * scalar, result.x());
        assertEquals(y * scalar, result.y());
        assertEquals(z * scalar, result.z());
    }

    @Test
    void shouldMultiplyByZero() {

        // Arrange
        double x = 1.0;
        double y = -2.0;
        double z = 3.0;
        double scalar = 0.0;

        Vector3 vector = new Vector3(x, y, z);

        // Act
        Vector3 result = vector.multiply(scalar);

        // Assert
        assertEquals(0.0, result.x());
        assertEquals(0.0, result.y());
        assertEquals(0.0, result.z());
    }

    @Test
    void shouldDivideByPositiveScalar() {

        // Arrange
        double x = 4.0;
        double y = 8.0;
        double z = 12.0;
        double scalar = 4.0;

        Vector3 vector = new Vector3(x, y, z);

        // Act
        Vector3 result = vector.divide(scalar);

        // Assert
        assertEquals(x / scalar, result.x());
        assertEquals(y / scalar, result.y());
        assertEquals(z / scalar, result.z());
    }

    @Test
    void shouldDivideByNegativeScalar() {

        // Arrange
        double x = 4.0;
        double y = -8.0;
        double z = 12.0;
        double scalar = -2.0;

        Vector3 vector = new Vector3(x, y, z);

        // Act
        Vector3 result = vector.divide(scalar);

        // Assert
        assertEquals(x / scalar, result.x());
        assertEquals(y / scalar, result.y());
        assertEquals(z / scalar, result.z());
    }

    @Test
    void shouldDivideByOne() {

        // Arrange
        double x = 4.0;
        double y = -8.0;
        double z = 12.0;
        double scalar = 1.0;

        Vector3 vector = new Vector3(x, y, z);

        // Act
        Vector3 result = vector.divide(scalar);

        // Assert
        assertEquals(x, result.x());
        assertEquals(y, result.y());
        assertEquals(z, result.z());
    }

    @Test
    void shouldFollowIEEE754DivisionSemantics() {

        // Arrange
        double x = 1.0;
        double y = -1.0;
        double z = 0.0;

        Vector3 vector = new Vector3(x, y, z);

        // Act
        Vector3 result = vector.divide(0.0);

        // Assert
        assertTrue(Double.isInfinite(result.x()));
        assertTrue(Double.isInfinite(result.y()));
        assertTrue(Double.isNaN(result.z()));
    }

    @Test
    void shouldCalculateDotProduct() {

        // Arrange
        double x1 = 1.0;
        double y1 = 2.0;
        double z1 = 3.0;

        double x2 = 4.0;
        double y2 = 5.0;
        double z2 = 6.0;

        Vector3 left = createVector(x1, y1, z1);
        Vector3 right = createVector(x2, y2, z2);

        // Act
        double result = left.dot(right);

        // Assert
        assertEquals(
                x1 * x2
                        + y1 * y2
                        + z1 * z2,
                result);
    }

    @Test
    void shouldReturnZeroForOrthogonalVectors() {

        // Arrange
        Vector3 xAxis = createVector(1.0, 0.0, 0.0);
        Vector3 yAxis = createVector(0.0, 1.0, 0.0);

        // Act
        double result = xAxis.dot(yAxis);

        // Assert
        assertEquals(0.0, result);
    }

    @Test
    void shouldReturnZeroWhenOneVectorIsZero() {

        // Arrange
        Vector3 vector = createVector(3.0, -2.0, 7.0);
        Vector3 zero = createVector(0.0, 0.0, 0.0);

        // Act
        double result = vector.dot(zero);

        // Assert
        assertEquals(0.0, result);
    }

    @Test
    void shouldBeCommutative() {

        // Arrange
        Vector3 left = createVector(1.0, 2.0, 3.0);
        Vector3 right = createVector(4.0, 5.0, 6.0);

        // Act
        double leftRight = left.dot(right);
        double rightLeft = right.dot(left);

        // Assert
        assertEquals(leftRight, rightLeft);
    }

    @Test
    void shouldCalculateCrossProductOfBasisVectors() {

        // Arrange
        Vector3 xAxis = createVector(1.0, 0.0, 0.0);
        Vector3 yAxis = createVector(0.0, 1.0, 0.0);

        // Act
        Vector3 result = xAxis.cross(yAxis);

        // Assert
        assertEquals(0.0, result.x());
        assertEquals(0.0, result.y());
        assertEquals(1.0, result.z());
    }

    @Test
    void shouldBeAntiCommutative() {

        // Arrange
        Vector3 left = createVector(1.0, 2.0, 3.0);
        Vector3 right = createVector(4.0, 5.0, 6.0);

        // Act
        Vector3 leftRight = left.cross(right);
        Vector3 rightLeft = right.cross(left);

        // Assert
        assertEquals(-rightLeft.x(), leftRight.x());
        assertEquals(-rightLeft.y(), leftRight.y());
        assertEquals(-rightLeft.z(), leftRight.z());
    }

    @Test
    void shouldReturnZeroVectorForParallelVectors() {

        // Arrange
        Vector3 vector = createVector(1.0, 2.0, 3.0);

        // Act
        Vector3 result = vector.cross(vector);

        // Assert
        assertEquals(0.0, result.x());
        assertEquals(0.0, result.y());
        assertEquals(0.0, result.z());
    }

    @Test
    void shouldProduceVectorOrthogonalToOperands() {

        // Arrange
        Vector3 left = createVector(1.0, 2.0, 3.0);
        Vector3 right = createVector(4.0, 5.0, 6.0);

        // Act
        Vector3 result = left.cross(right);

        // Assert
        assertEquals(0.0, result.dot(left));
        assertEquals(0.0, result.dot(right));
    }

    @Test
    void shouldCalculateCrossProduct() {

        // Arrange
        Vector3 left = createVector(1.0, 2.0, 3.0);
        Vector3 right = createVector(4.0, 5.0, 6.0);

        // Act
        Vector3 result = left.cross(right);

        // Assert
        assertEquals(-3.0, result.x());
        assertEquals(6.0, result.y());
        assertEquals(-3.0, result.z());
    }

    @Test
    void shouldReturnZeroMagnitudeSquaredForZeroVector() {

        // Arrange
        Vector3 vector = Vector3.ZERO;

        // Act
        double magnitudeSquared = vector.magnitudeSquared();

        // Assert
        assertEquals(0.0, magnitudeSquared);
    }

    @Test
    void shouldReturnOneMagnitudeSquaredForUnitVectors() {

        // Assert
        assertEquals(1.0, Vector3.UNIT_X.magnitudeSquared());
        assertEquals(1.0, Vector3.UNIT_Y.magnitudeSquared());
        assertEquals(1.0, Vector3.UNIT_Z.magnitudeSquared());
    }

    @Test
    void shouldCalculateMagnitudeSquared() {

        // Arrange
        Vector3 vector = createVector(2.0, 3.0, 6.0);

        // Act
        double magnitudeSquared = vector.magnitudeSquared();

        // Assert
        assertEquals(49.0, magnitudeSquared);
    }

    @Test
    void shouldReturnZeroMagnitudeForZeroVector() {

        // Arrange
        Vector3 vector = Vector3.ZERO;

        // Act
        double magnitude = vector.magnitude();

        // Assert
        assertEquals(0.0, magnitude);
    }

    @Test
    void shouldReturnOneMagnitudeForUnitVectors() {

        // Assert
        assertEquals(1.0, Vector3.UNIT_X.magnitude());
        assertEquals(1.0, Vector3.UNIT_Y.magnitude());
        assertEquals(1.0, Vector3.UNIT_Z.magnitude());
    }

    @Test
    void shouldCalculateMagnitude() {

        // Arrange
        Vector3 vector = createVector(3.0, 4.0, 0.0);

        // Act
        double magnitude = vector.magnitude();

        // Assert
        assertEquals(5.0, magnitude);
    }

    @Test
    void shouldCalculateMagnitudeInThreeDimensions() {

        // Arrange
        Vector3 vector = createVector(1.0, 2.0, 2.0);

        // Act
        double magnitude = vector.magnitude();

        // Assert
        assertEquals(3.0, magnitude);
    }

    @Test
    void shouldNormalizeZeroVector() {

        // Arrange
        Vector3 vector = Vector3.ZERO;

        // Act
        Vector3 normalized = vector.normalize();

        // Assert
        assertEquals(Vector3.ZERO, normalized);
    }

    @Test
    void shouldNormalizeUnitVectors() {

        assertEquals(Vector3.UNIT_X, Vector3.UNIT_X.normalize());
        assertEquals(Vector3.UNIT_Y, Vector3.UNIT_Y.normalize());
        assertEquals(Vector3.UNIT_Z, Vector3.UNIT_Z.normalize());
    }

    @Test
    void shouldNormalizeVector() {

        // Arrange
        Vector3 vector = createVector(3.0, 4.0, 0.0);

        // Act
        Vector3 normalized = vector.normalize();

        // Assert
        assertEquals(createVector(0.6, 0.8, 0.0), normalized);
    }

    @Test
    void shouldReturnUnitMagnitudeForNormalizedVector() {

        // Arrange
        Vector3 vector = createVector(3.0, 4.0, 5.0);

        // Act
        Vector3 normalized = vector.normalize();

        // Assert
        assertEquals(1.0, normalized.magnitude(), 1.0E-15);
    }

    @Test
    void shouldReturnZeroDistanceSquaredForSameVector() {

        // Arrange
        Vector3 vector = createVector(2.0, -3.0, 5.0);

        // Act
        double distanceSquared = vector.distanceSquared(vector);

        // Assert
        assertEquals(0.0, distanceSquared);
    }

    @Test
    void shouldCalculateDistanceSquaredBetweenUnitVectors() {

        assertEquals(2.0, Vector3.UNIT_X.distanceSquared(Vector3.UNIT_Y));
        assertEquals(2.0, Vector3.UNIT_Y.distanceSquared(Vector3.UNIT_Z));
        assertEquals(2.0, Vector3.UNIT_Z.distanceSquared(Vector3.UNIT_X));
    }

    @Test
    void shouldCalculateDistanceSquaredBetweenVectors() {

        // Arrange
        Vector3 first = createVector(1.0, 2.0, 3.0);
        Vector3 second = createVector(4.0, 6.0, 3.0);

        // Act
        double distanceSquared = first.distanceSquared(second);

        // Assert
        assertEquals(25.0, distanceSquared);
    }

    @Test
    void shouldBeSymmetric() {

        // Arrange
        Vector3 first = createVector(1.0, 2.0, 3.0);
        Vector3 second = createVector(4.0, 6.0, 3.0);

        // Assert
        assertEquals(
                first.distanceSquared(second),
                second.distanceSquared(first));
    }

    @Test
    void shouldBeIndependentOfTranslation() {

        // Arrange
        Vector3 offset = createVector(10.0, 20.0, 30.0);

        Vector3 first = createVector(1.0, 2.0, 3.0);
        Vector3 second = createVector(4.0, 6.0, 3.0);

        // Assert
        assertEquals(
                first.distanceSquared(second),
                first.add(offset).distanceSquared(second.add(offset)));
    }


    @Test
    void shouldReturnZeroDistanceForSameVector() {

        // Arrange
        Vector3 vector = createVector(2.0, -3.0, 5.0);

        // Act
        double distance = vector.distance(vector);

        // Assert
        assertEquals(0.0, distance);
    }

    @Test
    void shouldCalculateDistanceBetweenUnitVectors() {

        assertEquals(Math.sqrt(2.0), Vector3.UNIT_X.distance(Vector3.UNIT_Y));
        assertEquals(Math.sqrt(2.0), Vector3.UNIT_Y.distance(Vector3.UNIT_Z));
        assertEquals(Math.sqrt(2.0), Vector3.UNIT_Z.distance(Vector3.UNIT_X));
    }

    @Test
    void shouldCalculateDistanceBetweenVectors() {

        // Arrange
        Vector3 first = createVector(1.0, 2.0, 3.0);
        Vector3 second = createVector(4.0, 6.0, 3.0);

        // Act
        double distance = first.distance(second);

        // Assert
        assertEquals(5.0, distance);
    }

    @Test
    void distanceShouldBeSymmetric() {

        // Arrange
        Vector3 first = createVector(1.0, 2.0, 3.0);
        Vector3 second = createVector(4.0, 6.0, 3.0);

        // Assert
        assertEquals(
                first.distance(second),
                second.distance(first));
    }

    @Test
    void distanceShouldBeIndependentOfTranslation() {

        // Arrange
        Vector3 offset = createVector(10.0, 20.0, 30.0);

        Vector3 first = createVector(1.0, 2.0, 3.0);
        Vector3 second = createVector(4.0, 6.0, 3.0);

        // Assert
        assertEquals(
                first.distance(second),
                first.add(offset).distance(second.add(offset)));
    }


    private Vector3 createVector(double x, double y, double z) {
        return new Vector3(x, y, z);
    }
}