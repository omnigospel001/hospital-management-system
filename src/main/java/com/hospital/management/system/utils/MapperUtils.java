package com.hospital.management.system.utils;

import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MapperUtils {
    public static <E, R> List<R> mapList(List<E> source, Function<E, R> mapper) {
        return source.stream().map(mapper).collect(Collectors.toList());
    }
}

