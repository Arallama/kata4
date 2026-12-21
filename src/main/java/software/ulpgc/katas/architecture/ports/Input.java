package software.ulpgc.katas.architecture.ports;

public interface Input {

    Parameter get(String key);

    interface Parameter{
        String asString();

        int asInteger();
    }
}
