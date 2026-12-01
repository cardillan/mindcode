package io.github.cardillan.mindcode.util;

import org.jspecify.annotations.NullMarked;

import java.util.Comparator;
import java.util.function.Function;

@NullMarked
public record Tuple2<E1, E2>(E1 e1, E2 e2) {

    public E1 e1() {
        return e1;
    }

    public E2 e2() {
        return e2;
    }

    public static <E1, E2> Tuple2<E1, E2> of(E1 e1, E2 e2) {
        return new Tuple2<>(e1, e2);
    }

    public static <E> Tuple2<E, E> ofSame(E e1, E e2) {
        return new Tuple2<>(e1, e2);
    }

    public static <T1, T2, U1 extends Comparable<U1>, U2 extends Comparable<U2>> Comparator<Tuple2<T1, T2>> comparingFromLeft(
            Function<? super T1, ? extends U1> keyExtractor1, Function<? super T2, ? extends U2> keyExtractor2) {
        Function<Tuple2<T1, T2>, U1> extractor1 = (Tuple2<T1, T2> t) -> keyExtractor1.apply(t.e1());
        Function<Tuple2<T1, T2>, U2> extractor2 = (Tuple2<T1, T2> t) -> keyExtractor2.apply(t.e2());
        Comparator<Tuple2<T1, T2>> comparator1 = Comparator.comparing(extractor1);
        Comparator<Tuple2<T1, T2>> comparator2 = Comparator.comparing(extractor2);
        return comparator1.thenComparing(comparator2);
    }

    public static <T1, T2, U1 extends Comparable<U1>, U2 extends Comparable<U2>> Comparator<Tuple2<T1, T2>> comparingFromRight(
            Function<? super T1, ? extends U1> keyExtractor1, Function<? super T2, ? extends U2> keyExtractor2) {
        Function<Tuple2<T1, T2>, U1> extractor1 = (Tuple2<T1, T2> t) -> keyExtractor1.apply(t.e1());
        Function<Tuple2<T1, T2>, U2> extractor2 = (Tuple2<T1, T2> t) -> keyExtractor2.apply(t.e2());
        Comparator<Tuple2<T1, T2>> comparator1 = Comparator.comparing(extractor1);
        Comparator<Tuple2<T1, T2>> comparator2 = Comparator.comparing(extractor2);
        return comparator2.thenComparing(comparator1);
    }
}
