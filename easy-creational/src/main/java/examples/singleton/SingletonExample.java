package examples.singleton;

import singleton.SingletonRegistry;

public class SingletonExample {

    public static void main(String[] args) {

        ConfigManager c1 = SingletonRegistry.getInstance(ConfigManager.class);

        ConfigManager c2 = SingletonRegistry.getInstance(ConfigManager.class);

        System.out.println(c1 == c2);

        System.out.println(SingletonRegistry.size());

    }

}