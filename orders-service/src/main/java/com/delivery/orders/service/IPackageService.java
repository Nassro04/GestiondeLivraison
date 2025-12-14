package com.delivery.orders.service;

import com.delivery.orders.entity.Package;

import java.util.List;

public interface IPackageService {
    Package createPackage(Package pkg);
    Package getPackageById(Long id);
    Package getPackageByTrackingCode(String trackingCode);
    List<Package> getAllPackages();
    List<Package> getPackagesByOrderId(Long orderId);
    List<Package> getFragilePackages();
    Package updatePackage(Long id, Package packageDetails);
    void deletePackage(Long id);
}
