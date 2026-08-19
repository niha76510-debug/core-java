public class OS {
    public static void main(String[] args) {

        String name = "Windows";
        String version = "11";
        String developer = "Microsoft";
        String license = "Commercial";
        int releaseYear = 2021;
        String architecture = "64-bit";
        double size = 5.2;
        boolean gui = true;
        String fileSystem = "NTFS";
        String language = "English";

        System.out.println("----- Operating System Details -----");
        System.out.println("Name: " + name);
        System.out.println("Version: " + version);
        System.out.println("Developer: " + developer);
        System.out.println("License: " + license);
        System.out.println("Release Year: " + releaseYear);
        System.out.println("Architecture: " + architecture);
        System.out.println("Size: " + size + " GB");
        System.out.println("GUI: " + gui);
        System.out.println("File System: " + fileSystem);
        System.out.println("Language: " + language);
    }
}