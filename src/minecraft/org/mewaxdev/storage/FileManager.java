package org.mewaxdev.storage;

import com.google.gson.Gson;

import java.io.*;
import java.lang.reflect.Type;
import java.util.UUID;

public class FileManager {
    private static Gson gson = new Gson();

    private static File ROOT_DIR = new File("MewaxClient");
    private static File MODS_DIR = new File(ROOT_DIR, "mods");
    private static File SETTINGS = new File(ROOT_DIR, "settings");

    public static void init() {
        initFS(ROOT_DIR);
        initFS(MODS_DIR);
        initFS(SETTINGS);
    }

    private static void initFS(File file) {
        if (!file.exists()) {
            file.mkdirs();
        }
    }

    public static Gson getGson() {
        return gson;
    }

    public static File getFS_Dir(String dir_name) {
        if (new File(ROOT_DIR, dir_name).exists()) {
            return new File(ROOT_DIR, dir_name);
        } else {
            return ROOT_DIR;
        }
    }

    public static boolean writeFile(File file, Object obj) {
        try {
            if (!file.exists()) {
                file.createNewFile();
            }

            FileOutputStream outputStream = new FileOutputStream(file);
            outputStream.write(gson.toJson(obj).getBytes());
            outputStream.flush();
            outputStream.close();
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static <T extends Object> T readFile(File file, Class<T> c) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

            StringBuilder builder = new StringBuilder();
            String line;

            while ((line = bufferedReader.readLine()) != null) {
                builder.append(line);
            }
            bufferedReader.close();
            inputStreamReader.close();
            fileInputStream.close();

            return gson.fromJson(builder.toString(), c);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static <T extends Object> T readFromJson(File file, Type type) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

            StringBuilder builder = new StringBuilder();
            String line;

            while ((line = bufferedReader.readLine()) != null) {
                builder.append(line);
            }
            bufferedReader.close();
            inputStreamReader.close();
            fileInputStream.close();

            return gson.fromJson(builder.toString(), type);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public class UserProfile {
        public String name;
        public UUID id;
        public MCToken mcToken;

        public class MCToken {
            public String accessToken;
            public String tokenType;
            public long expireTimeMs;
            public XblXsts xblXsts;

            public class XblXsts {
            }
        }
    }

    public static UserProfile readUserProfile(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            InputStreamReader inputStreamReader = new InputStreamReader(fileInputStream);
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

            StringBuilder builder = new StringBuilder();
            String line;

            while ((line = bufferedReader.readLine()) != null) {
                builder.append(line);
            }
            bufferedReader.close();
            inputStreamReader.close();
            fileInputStream.close();

            UserProfile userProfile = gson.fromJson(builder.toString(), UserProfile.class);
            return userProfile;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
