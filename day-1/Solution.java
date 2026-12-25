import java.nio.*;
import java.util.*;

void main() {
	try {
		Path path = Paths.get("input.txt");
		List<String> ids = Files.readAllLines(path);
		Map<String, Long> counts = ids.stream()
			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		Long result = counts.entrySet()
			.stream()
			.sorted(Map.Entry.comparingByValue(Collections.reverseOrder()))
			.limit(3)
			.map(Map.Entry::getKey)
			.map(Long::parseLong)
			.reduce(1L, (a, b) -> a * b);
		IO.println(result);
	} catch (Exception e) {
		e.printStackTrace();
	}
		
}
