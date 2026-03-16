package ru.vasko1300.CoreModules;

import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class K1_6_9_printTextPerRole {
    public static void main(String[] args) {
        String[] roles = {"Городничий","Аммос Федорович","Артемий Филиппович","Лука Лукич"};
        String[] textLines = {
                "Городничий: Я пригласил вас, господа, с тем, чтобы сообщить вам пренеприятное известие: к нам едет ревизор."
                ,"Аммос Федорович: Как ревизор?"
                ,"Артемий Филиппович: Как ревизор?"
                ,"Городничий: Ревизор из Петербурга, инкогнито. И еще с секретным предписаньем."
                ,"Аммос Федорович: Вот те на!"
                ,"Артемий Филиппович: Вот не было заботы, так подай!"
                ,"Лука Лукич: Господи боже! еще и с секретным предписаньем!"};

//        System.out.print(printTextPerRoleGod(roles, textLines));
//        System.out.print(printTextPerRoleWithPattern(roles, textLines));
//        System.out.print(printTextPerRoleWithReplaceFirst(roles, textLines));
        System.out.print(printTextPerRoleWithStartsWith(roles, textLines));
    }

    public static String printTextPerRoleWithStartsWith(String[] roles, String[] textLines) {
        StringBuilder sb = new StringBuilder();

        for (String role : roles) {
            sb.append(role).append(":\n");
            for (int i = 0; i < textLines.length; i++) {
                if (textLines[i].startsWith(role + ":")) {
                    sb.append(String.valueOf(i + 1)).append(") ").append(textLines[i].replaceFirst(".*?: ", "")).append("\n");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public static String printTextPerRoleWithReplaceFirst(String[] roles, String[] textLines) {
        StringBuilder sb = new StringBuilder();

        for (String role : roles) {
            sb.append(role + ":\n");
            for (int i = 0; i < textLines.length; i++) {
                String roleFromReplica = textLines[i].replaceFirst(":.*", "");
                if (role.equals(roleFromReplica)) {
                    sb.append(String.valueOf(i + 1) + ") " + textLines[i].replaceFirst(".*?: ", "") + "\n");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public static String printTextPerRoleWithPattern(String[] roles, String[] textLines) {
        StringBuilder sb = new StringBuilder();
        Pattern p = Pattern.compile("(\\p{L}+(?: \\p{L}+)*):");
        Pattern pWithColone = Pattern.compile("(\\p{L}+(?: \\p{L}+)*: )");

        for (String role : roles) {
            sb.append(role + ":\n");
            for (String replica : textLines) {
                Matcher m = p.matcher(replica);
                String roleFromReplica = m.find() ? m.group(1) : null;
                if (role.equals(roleFromReplica)) {
                    sb.append(replica.replaceFirst(".*: ", "") + "\n");
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public static String printTextPerRoleGod(String[] roles, String[] textLines) {
        Map<String, List<String[]>> table = new LinkedHashMap<>();

//        Заполняем ключи карты ролями (их всего 4)
        Pattern rp = Pattern.compile("(\\p{L}+(?: \\p{L}+)*):");
        for (int i = 0; i < roles.length; i++) {
            table.put(roles[i], new ArrayList<>());
        }

//        Заполняем значения карты репликами, записывая для вычисленной роли
        for (int i = 0; i < textLines.length; i++) {
            Matcher rm = rp.matcher(textLines[i]);
            String roleFromReplica = rm.find() ? rm.group(1) : null;
            table.get(roleFromReplica).add(new String[]{String.valueOf(i + 1), textLines[i]});
        }

//        Формируем строку сначала ролью
        StringBuilder sb = new StringBuilder("");
        for (String role : table.keySet()) {
            sb = sb.append(role + ":" + "\n");

//            Далее формируем строку репликами по указанной роли
            List<String[]> values = table.get(role);
            for (String[] replica : values) {
                sb = sb.append(replica[0] + ") " + replica[1] + "\n");
            }
            sb = sb.append("\n");
        }
        return sb.toString();
    }
}
