package com.devsoftec.jaap.cliente.shared.domain;

public final class WordMother {

    public static String random() {
        return MotherCreator.random().lorem().word();
    }
}
