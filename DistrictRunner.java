class DistrictRunner
{
    public static void main(String[] args)
    {
        String stateName = "Karnataka";

        String[] totalDistricts =DistrictsOfStates.findDistrictsByStateName(stateName);

        int districts = totalDistricts.length;

        System.out.println("districts=" + districts);
    }
}