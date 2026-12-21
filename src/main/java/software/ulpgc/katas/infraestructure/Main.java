package software.ulpgc.katas.infraestructure;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.usercases.CalculateFibonnaciSeriesUseCase;
import software.ulpgc.katas.infraestructure.adapters.JavalinContextInput;
import software.ulpgc.katas.infraestructure.adapters.JsonSeriesSerializer;

public class Main {
    static void main() {
        Javalin.create(Main::init).start(8080);
    }

    private static void init(JavalinConfig config) {
        config.routes.get("/fibonnaci", c->fibonnaci(c));
    }

    private static void fibonnaci(Context context){
        Output output = new CalculateFibonnaciSeriesUseCase(new JsonSeriesSerializer()).execute(new JavalinContextInput(context));
        context.result(output.result());
    }
}
