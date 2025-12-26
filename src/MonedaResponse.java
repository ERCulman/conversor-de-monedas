import java.util.Map;

public record MonedaResponse(String base_code, Map<String, Double> conversion_rates) {
}
