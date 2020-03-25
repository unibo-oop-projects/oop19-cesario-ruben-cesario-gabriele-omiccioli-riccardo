package controller.stagehandler.playerhandler;

import java.util.EnumMap;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class PlayerHandlerImpl {

    private Map<Key, Boolean> key = new EnumMap<>(Key.class);

    public PlayerHandlerImpl() {
        this.key.putAll(Stream.of(Key.values())
                .map(value -> Map.<Key, Boolean>entry(value, false))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue)));
    }
}
