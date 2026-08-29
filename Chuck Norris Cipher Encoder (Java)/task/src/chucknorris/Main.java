package chucknorris;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Main game = new Main();
        game.start();
    }

    public void start() {
        while (true) {
            System.out.println("Please input operation (encode/decode/exit):");
            String command = sc.nextLine();
            switch (command) {
                case "encode" -> {
                    System.out.println("Input string:");
                    String input = sc.nextLine();
                    System.out.println("Encoded string:");
                    System.out.println(encode(input));

                }
                case "decode" -> {
                    System.out.println("Input encoded string:");
                    String input = sc.nextLine();
                    String decoded = decode(input);

                    if (decoded == null) {
                        System.out.println("Encoded string is not valid.");
                    } else {
                        System.out.println("Decoded string:");
                        System.out.println(decoded);
                    }
                }
                case "exit" -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> {
                    System.out.println("There is no '" + command + "' operation");
                }
            }
        }

    }

    public String encode(String toEncode) {
        StringBuilder binaryStream = new StringBuilder();

        for (char c : toEncode.toCharArray()) {
            binaryStream.append(String.format("%7s", Integer.toBinaryString(c)).replace(' ', '0'));
        }
        int i = 0;
        StringBuilder binariesOutput = new StringBuilder();

        while (i < binaryStream.length()) {
            char ch = binaryStream.charAt(i);
            int count = 0;

            while (i < binaryStream.length() && binaryStream.charAt(i) == ch) {
                i++;
                count++;
            }

            if (ch == '1') {
                binariesOutput.append("0 ");
            } else {
                binariesOutput.append("00 ");
            }

            binariesOutput.repeat("0", Math.max(0, count));

            if (i < binaryStream.length()) {
                binariesOutput.append(" ");
            }
        }
        return binariesOutput.toString();
    }

    public String decode(String toDecode) {
        if (!toDecode.matches("[0 ]+")) {
            return null;
        }

        String[] array = toDecode.trim().split("\\s+");

        if (array.length % 2 != 0) {
            return null;
        }

        StringBuilder binary = new StringBuilder();


        for (int i = 0; i < array.length; i += 2) {
            String prefix = array[i];
            String sequence = array[i + 1];

            if (!prefix.equals("0") && !prefix.equals("00")) {
                return null;
            }

            if (prefix.equals("0")) {
                binary.repeat("1", sequence.length());
            } else {
                binary.repeat("0", sequence.length());
            }
        }

        StringBuilder decodedText = new StringBuilder();

        if (binary.length() % 7 != 0) {
            return null;
        }

        for (int i = 0; i < binary.length(); i += 7) {
            String chunk = binary.substring(i, i + 7);

            int asciiCode = Integer.parseInt(chunk, 2);

            char letter = (char) asciiCode;

            decodedText.append(letter);
        }

        return  decodedText.toString();
    }
}