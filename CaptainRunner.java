class CaptainRunner
{
    public static void main(String[] args)
    {
        String countryName = "India";

        String[] totalCaptain =
            CricketCaptains.getCaptainAndViceCaptain(countryName);

        int captain = totalCaptain.length;

        System.out.println("captain=" + captain);
    }
}