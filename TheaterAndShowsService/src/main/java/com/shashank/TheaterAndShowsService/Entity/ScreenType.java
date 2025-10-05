package com.shashank.TheaterAndShowsService.Entity;

public enum ScreenType {
    Imax("IMax"),
    TwoD("2D"),
    ThreeD("3D");

    private String type;

    ScreenType(String type) {
        this.type=type;
    }

    public String getType() {
        return type;
    }
}
