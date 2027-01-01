class Solution {
    public String multiply(String multiplier, String multiplicand) {
        if (multiplier.equals("0") || multiplicand.equals("0"))
            return "0";

        if (multiplier.equals("1"))
            return multiplicand;

        if (multiplicand.equals("1"))
            return multiplier;

        var multiplierLength = multiplier.length();
        var multiplicandLength = multiplicand.length();
        var digits = new int[multiplierLength + multiplicandLength];

        for (var left = multiplierLength - 1; left >= 0; left--)
            for (var right = multiplicandLength - 1; right >= 0; right--) {
                var placeValue = left + right + 1;
                var partialProduct = (multiplier.charAt(left) - '0') * (multiplicand.charAt(right) - '0') + digits[placeValue];

                digits[placeValue] = partialProduct % 10;
                digits[placeValue - 1] += partialProduct / 10;
            }

        var product = new StringBuilder();

        for (var digit : digits)
            if (!product.isEmpty() || digit != 0)
                product.append(digit);

        return product.toString();
    }
}
