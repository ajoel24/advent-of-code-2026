import java.nio.*;
import java.util.*;

void main() {
	try {
		Path path = Paths.get("input.txt");
		List<String> ids = Files.readAllLines(path);
		Map<String, Long> counts = ids.stream()
			.filter(entry -> !entry.isBlank())
			.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
		Long resultOne = getMostOccurrences(counts);
		Long resultTwo = getLeastOccurrences(counts);
		IO.println(resultOne);
		IO.println(resultTwo);
	} catch (Exception e) {
		e.printStackTrace();
	}
		
}

Long getMostOccurrences(Map<String, Long> entries) {
		return entries.entrySet()
			.stream()
			.sorted(Map.Entry.comparingByValue(Collections.reverseOrder()))
			.limit(3)
			.map(Map.Entry::getKey)
			.map(Long::parseLong)
			.reduce(1L, (a, b) -> a * b);
}

Long getLeastOccurrences(Map<String, Long> entries) {
		return entries.entrySet()
			.stream()
			.sorted(Map.Entry.comparingByValue())
			.limit(3)
			.map(Map.Entry::getKey)
			.map(Long::parseLong)
			.reduce(1L, (a, b) -> a * b);
}
