//package org.firstinspires.ftc.teamcode.Experimentation;
//
//public class BangBangController {
//
//
//    public double bangBang (double targetRPM, double currentRPM, double bangBangError, double kS, double kP, double kV) {
//        CustomPIDF customPIDF = new CustomPIDF(kS, kV, kP);
//        double error = targetRPM - currentRPM;
//        double power;
//        if (error > bangBangError) {
//            power = 1.0;
//        }
//        else if (error < -bangBangError) {
//            power = 0.0;
//        }
//        else {
//            power = customPIDF.customPower(currentRPM, targetRPM);
//        }
//
//
//        return power;
//    }
//}
