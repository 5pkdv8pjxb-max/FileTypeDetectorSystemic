import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static final Map<String, byte[]> types = new HashMap<>();

    static {
        // Первые три байта для каждого формата
        types.put("mp3", new byte[]{0x49, 0x44, 0x33});
        types.put("png", new byte[]{(byte) 0x89, 0x50, 0x4E});
        types.put("gif", new byte[]{0x47, 0x49, 0x46});
        types.put("jpg", new byte[]{(byte) 0xFF, (byte) 0xD8, (byte) 0xFF});
    }

    static String detectFileType(String path) throws IOException {
        try (FileInputStream file = new FileInputStream(path)) {
            byte[] header = file.readNBytes(3);

            // Сравниваем начало файла с сигнатурами из таблицы
            for (Map.Entry<String, byte[]> entry : types.entrySet()) {
                if (Arrays.equals(header, entry.getValue())) {
                    return entry.getKey();
                }
            }
            return "Неизвестно";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Введите путь к файлу: ");
        String path = input.nextLine().trim().replace("\"", "");
        if (path.isEmpty()) {
            System.out.println("Путь не указан");
            return;
        }

        try {
            System.out.println("Формат файла: " + detectFileType(path));
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
    }
}
