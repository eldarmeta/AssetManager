package com.eldar.assetmanager;

import java.util.ArrayList;
import java.util.List;

public class AssetManager {
    public static void main(String[] args) {

        List<Asset> myAssets = new ArrayList<>();

        myAssets.add(new House(
                "my primary house",
                "2021-06-10",
                350_000.00,
                "1222 Breeze Ln, Temple Terrace,Fl",
                2,
                1800,
                6000
        ));

        myAssets.add( new House(
                "my vacation house",
                "2022-05-01",
                420_000.00,
                "1212 Beach rd, Clearwater, Fl",
                1,
                1500,
                10000
        ));

        myAssets.add(new Vehicle(
                "Eldar's sport car",
                "2020-05-01",
                42_000,
                "BMW M5",
                2019,
                125_500
        ));

        myAssets.add(new Vehicle(
                "my regular car",
                "2023-03-20",
                28_000.00,
                "Toyota Corolla",
                2022,
                38_000
        ));

        System.out.println("asset report");
        System.out.println("************");

        for (Asset asset : myAssets) {
            String extra = "";

            if (asset instanceof  House) {
                House house = (House) asset;
                extra = " | House at: " + house.getAddress();
            } else if ( asset instanceof  Vehicle) {
                Vehicle vehicle = (Vehicle)  asset;
                extra = " | Vehicle: " + vehicle.getYear() + " " + vehicle.getMakeModel();
            }

            System.out.printf("%s | acquired: %s | paid: $%,.2f | value: $%,.2f%s%n",
                    asset.getDateAcquired(),
                    asset.getDateAcquired(),
                    asset.getOriginalCost(),
                    asset.getValue(),
                    extra
                    );
        }
    }
}
