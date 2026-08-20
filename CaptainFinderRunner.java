class CaptainFinderRunner
{
    public static void main(String[] args)
    {
        String countryName = "India";

        String[] totalCaptain =
            CaptainFinder.getCaptainAndViceCaptain(countryName);

        int product = totalCaptain.length;

        System.out.println("product=" + product);
    }
}