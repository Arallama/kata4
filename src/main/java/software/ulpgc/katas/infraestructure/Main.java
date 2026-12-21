package software.ulpgc.katas.infraestructure;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import org.jetbrains.annotations.NotNull;

public class Main {
    static void main() {
        Javalin.create(Main::init).start(8080);
    }

    private static void init(JavalinConfig config) {
        config.routes.get("/hello/{name}", Main::hello);
    }

    private static void hello(@NotNull Context context) {
        context.result("Hola" + context.pathParam("name") + "!!");
    }
}
