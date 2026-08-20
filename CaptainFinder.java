class CaptainFinder
{
    public static String[] getCaptainAndViceCaptain(String countryName)
    {
        System.out.println("running CaptainFinder in getCaptainAndViceCaptain");
        System.out.println("countryName=" + countryName);

        if(countryName == "India")
        {
            System.out.println("India is the country");

            String[] captain = {"Captain: Shubman Gill","Vice Captain: Rishabh Pant"};

            return captain;
        }

        else if(countryName == "Australia")
        {
            System.out.println("Australia is the country");

            String[] captain = {"Captain: Pat Cummins","Vice Captain: Steve Smith"};

            return captain;
        }

        else if(countryName == "England")
        {
            System.out.println("England is the country");

            String[] captain = {"Captain: Ben Stokes","Vice Captain: Harry Brook"};

            return captain;
        }

        else if(countryName == "Pakistan")
        {
            System.out.println("Pakistan is the country");

            String[] captain = {"Captain: Babar Azam","Vice Captain: Mohammad Rizwan"};

            return captain;
        }

        else if(countryName == "SouthAfrica")
        {
            System.out.println("SouthAfrica is the country");

            String[] captain = {"Captain: Temba Bavuma","Vice Captain: Aiden Markram"};

            return captain;
        }

        else if(countryName == "NewZealand")
        {
            System.out.println("NewZealand is the country");

            String[] captain = {"Captain: Mitchell Santner","Vice Captain: Daryl Mitchell"};

            return captain;
        }

        else if(countryName == "SriLanka")
        {
            System.out.println("SriLanka is the country");

            String[] captain = {"Captain: Charith Asalanka","Vice Captain: Kusal Mendis"};

            return captain;
        }

        else if(countryName == "Bangladesh")
        {
            System.out.println("Bangladesh is the country");

            String[] captain = {"Captain: Najmul Hossain Shanto","Vice Captain: Mehidy Hasan Miraz"};

            return captain;
        }

        else if(countryName == "Afghanistan")
        {
            System.out.println("Afghanistan is the country");

            String[] captain = {"Captain: Hashmatullah Shahidi","Vice Captain: Ibrahim Zadran"};

            return captain;
        }

        else if(countryName == "WestIndies")
        {
            System.out.println("WestIndies is the country");

            String[] captain = {"Captain: Shai Hope","Vice Captain: Brandon King"};

            return captain;
        }

        System.out.println("name not matched, return empty");

        String[] empty = {};
        return empty;
    }
}
