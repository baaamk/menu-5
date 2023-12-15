package menu.view;

import java.util.List;
import java.util.function.Supplier;

public class InputView {
    private static final String DELIMITER = ",";

    private final Supplier<String> reader;
    private final Writer writer;

    public InputView(Supplier<String> reader, Writer writer) {
        this.reader = reader;
        this.writer = writer;
    }

    public List<String> readCoachNames() {
        writer.writeLine("코치의 이름을 입력해 주세요. (, 로 구분)");
        String coachNames = reader.get();
        return parseStringByDelimiter(coachNames);
    }

    private List<String> parseStringByDelimiter(String string) {
        validateDelimiter(string);
        return List.of(string.split(DELIMITER));
    }

    private void validateDelimiter(String string) {
        if (string.startsWith(DELIMITER) || string.endsWith(DELIMITER)) {
            throw new IllegalArgumentException(String.format("[ERROR] 구분자 %s 로 시작하거나 끝날 수 없습니다.", DELIMITER));
        }
    }
}
