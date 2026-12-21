package software.ulpgc.katas.architecture.usercases;

import software.ulpgc.katas.architecture.model.Series;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.ports.SeriesSerializer;

public class CalculateFibonnaciSeriesUseCase implements UseCase{
    private final SeriesSerializer serializer;

    public CalculateFibonnaciSeriesUseCase(SeriesSerializer serializer) {
        this.serializer = serializer;
    }

    @Override
    public Output execute(Input input) {
        Series series = fibonnaci(input.get("n").asInteger());
        return new Output() {
            @Override
            public String result() {
                return serializer.serialize(series);
            }
        };
    }

    private static Series fibonnaci(int n) {
        Series series = new Series();
        int a = 0;
        int b = 1;
        for (int i = 0; i < n; i ++){
            series = series.put(a);
            a = b;
            b += series.last();
        }
        return series;
    }
}
