package core;

import java.util.ArrayList;
import java.util.Comparator;
import place.House;

public class Statistics 
{
    private ArrayList<String> getTop3HousesByMetric(DomusControl domusControl, ArrayList<String> userHousesList, Comparator<House> metric, String unit)
    {
        ArrayList<House> houses = new ArrayList<>();

        for (String houseId : userHousesList) 
        {
            houses.add(domusControl.getHouse(houseId));
        }

        houses.sort(metric);

        ArrayList<String> top3Houses = new ArrayList<>();
        for (House house : houses) 
        {
            top3Houses.add(house.getAddress() + " - " + metric.compare(house, house) + " " + unit);
        }

        return new ArrayList<>(top3Houses.subList(0, Math.min(3, top3Houses.size())));
    }
    
    public ArrayList<String> getTop3HouseWithMostRooms(DomusControl domusControl, ArrayList<String> UserHousesList)
    {
        Comparator<House> roomsComparator = Comparator.comparingInt(House::getNumberOfRooms).reversed();
        return getTop3HousesByMetric(domusControl, UserHousesList, roomsComparator, "rooms");
    }

    public ArrayList<String> getTop3HouseWithMostDevices(DomusControl domusControl, ArrayList<String> UserHousesList)
    {
        Comparator<House> devicesComparator = Comparator.comparingInt(House::getNumberOfDevices).reversed();
        return getTop3HousesByMetric(domusControl, UserHousesList, devicesComparator, "devices");
    }

    public int getHouseConsumption(DomusControl domusControl, String houseId)
    {
        int totalConsumption = 0;

        House house = domusControl.getHouse(houseId);            
        if (house != null) 
        {
            totalConsumption = house.getTotalConsumption();
        }
        

        return totalConsumption;
    }


}
