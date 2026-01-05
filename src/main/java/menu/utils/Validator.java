package menu.utils;

public class Validator {
    // 빈 입력 검증
    public static void validateNotBlank(String input, String errorMessage) {
        if (input == null || input.isBlank()) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    // 숫자 입력검증
    static void validateNumber(String input) {
        if (input == null || !input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 숫자를 입력해야 합니다.");
        }
    }

    // 숫자의 범위 검증(1~31임)
    public static void validateDate(String input) {
        if (!input.matches("\\d+")) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 날짜입니다.");
        }
        int date = Integer.parseInt(input);
        if (date < 1 || date > 31) {
            throw new IllegalArgumentException("[ERROR] 유효하지 않은 날짜입니다.");
        }
    }

    // 정수 범위 체크
    public static int validatePositiveIntInRange(String input, int min, int max, String errorMessage) {
        if (input == null || !input.matches("\\d+")) {
            throw new IllegalArgumentException(errorMessage);
        }
        int value = Integer.parseInt(input);
        if (value < min || value > max) {
            throw new IllegalArgumentException(errorMessage);
        }
        return value;
    }

    // 허용 값 집합 중 하나인지
    public static void validateOneOf(String input, java.util.Set<String> allowed, String errorMessage) {
        validateNotBlank(input, errorMessage);
        if (!allowed.contains(input)) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    // 콤마로 구분된 입력 검증(이상한 구조가 아닌지)
    public static void validateCsv(String input, String errorMessage) {
        validateNotBlank(input, errorMessage);

        String trimmed = input.trim();

        if (trimmed.startsWith(",") || trimmed.endsWith(",") || trimmed.contains(",,")) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    // 콤마 기준 조각개수 세기 (a,b,c면 3개)
    public static void validateCsvTokenCount(String input, int min, int max, String errorMessage) {
        validateCsv(input, errorMessage);
        int count = input.split(",").length;
        if (count < min || count > max) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    // string 길이 제한
    public static void validateMaxLength(String input, int maxLen, String errorMessage) {
        validateNotBlank(input, errorMessage);
        if (input.length() > maxLen) {
            throw new IllegalArgumentException(errorMessage);
        }
    }

    // 시간 형식(HH:MM) 검증
    public static void validateTimeFormat(String input, String errorMessage) {
        validateNotBlank(input, errorMessage);
        // 00:00 ~ 23:59
        if (!input.matches("^([01]\\d|2[0-3]):[0-5]\\d$")) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
}