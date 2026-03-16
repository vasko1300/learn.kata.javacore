package ru.vasko1300.CoreModules;
// https://github.com/qcha/JBook/blob/master/jcore/object/equals.md

public class K2_1_8_OverrideEqualsAndHashCode {
    public static void main(String[] args) {
        ComplexNumber a = new ComplexNumber(1, 1);
        ComplexNumber b = new ComplexNumber(1, 1);
        System.out.println(a.equals(b));
        System.out.println(a.hashCode() == b.hashCode());
    }

    public static class ComplexNumber {
        private double re;
        private double im;

        public ComplexNumber() {
        }

        public ComplexNumber(double re, double im) {
            this.re = re;
            this.im = im;
        }

        public double getRe() {
            return re;
        }

        public double getIm() {
            return im;
        }

        @Override
        public int hashCode() {
            int result = 31;
            long lnum = Double.doubleToLongBits(re);
            result = result * 17 + (int) (lnum ^ (lnum >>> 32));
            lnum = Double.doubleToLongBits(im);
            result = result * 17 + (int) (lnum ^ (lnum >>> 32));
            return result;
//            return Objects.hash(re, im); - упрощенная форма всего кода
        }

        @Override
        public boolean equals(Object obj) {
            return this == obj || (obj instanceof ComplexNumber that)
                    && getClass() == that.getClass()
                    && Double.compare(this.im, that.im) == 0
                    && Double.compare(this.re, that.re) == 0;
        }
    }
}
