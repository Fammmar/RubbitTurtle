/*
Задание на лабораторную работу 15.
 Необходимо доделать приложение из 14 работы,
  таким образом чтобы сведения о введенном
 ip-адресе записывались в файл,
который создается программно в папке с проектом.
 Если верного адреса нет,
  то создается соответствующая запись
 */

import java.util.regex.*;//регулярки
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;


public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");

                String text = "В этом тексте есть IP-адреса:" +
                        " 192.168.1.1, 256.0.0.1 , " +
                        "010.010.010.010, 127.0.0.1," +
                        " 88.123.45.67.,254.0.1.1";

                ArrayList<String> iplist = new ArrayList<>();
                String ipPattern = "(\\b(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}" +
                        "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\b";

                Pattern pattern = Pattern.compile(ipPattern);
                Matcher matcher = pattern.matcher(text);
                String ips="";
                while (matcher.find()) {
                    iplist.add(matcher.group());
                }
                System.out.println("\u001B[32m"+"Найденные  IP-адреса:");
                for (String ip : iplist) {
                    System.out.println(ip);
                    ips=ips+", "+ip;
                }
                System.out.println(ips);
                try{
                    FileWriter file32= new FileWriter("ahmad32");
                    file32.write(ips);
                    try{
                        file32.close();
                    }catch (IOException e){
                        System.out.println("ошибка");
                    }
                }catch (IOException ex){
                    System.out.println("ошибка");
                }

            }
        }