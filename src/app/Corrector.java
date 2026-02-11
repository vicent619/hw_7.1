package app;

public class Corrector {
    public String handleData(String[] data) {
        StringBuilder stringBuilder = new StringBuilder();
        int count = 0;

        for (String str : data) {
            if (str.contains("b")) {
                str = str.replace("b", "o");
            }

            count++;
            stringBuilder
                    .append(count)
                    .append(") ")
                    .append(str)
                    .append("\n");
        }

        return stringBuilder.toString();
    }
}
