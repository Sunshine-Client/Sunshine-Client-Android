-keep,includedescriptorclasses class org.sunshine.pojavcontrols.** { *; }

-keep class org.sunshine.pojavcontrols.CustomControls {
    !static !transient <fields>;
    <init>();
}

-keep class org.sunshine.pojavcontrols.ControlData {
    !static !transient <fields>;
    <init>();
}

-keep class org.sunshine.pojavcontrols.ControlDrawerData {
    !static !transient <fields>;
    <init>();
}

-keep class org.sunshine.pojavcontrols.ControlJoystickData {
    !static !transient <fields>;
    <init>();
}

-keep enum org.sunshine.pojavcontrols.ControlDrawerData$Orientation { *; }
