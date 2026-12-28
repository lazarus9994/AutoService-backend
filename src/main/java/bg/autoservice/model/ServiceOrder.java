package bg.autoservice.model;

import bg.autoservice.enums.OrderStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class ServiceOrder {

    @Id
    @GeneratedValue
    private UUID uuid;

    @ManyToOne
    private final Vehicle vehicle;

    private final String createdByUser;

    private final LocalDateTime receivedAt;

    private final int odometer;

    private OrderStatus orderStatus;

    private LocalDateTime completedAt;

    @OneToMany(mappedBy = "serviceOrder", cascade = CascadeType.PERSIST)
    private List<ReportedIssue> reportedIssueList;

    @OneToMany(mappedBy = "serviceOrder", cascade = CascadeType.PERSIST)
    private List<ConditionNote> conditionNoteList;


    @OneToMany(mappedBy = "serviceOrder", cascade = CascadeType.PERSIST)
    private List<ServiceWork> serviceWorkList;

    @OneToMany(mappedBy = "serviceOrder", cascade = CascadeType.PERSIST)
    private List<UsedMaterials> usedMaterialsList;

    protected ServiceOrder() {
        this.vehicle = new Vehicle();
        this.createdByUser = "Default";
        this.receivedAt = LocalDateTime.now();
        this.odometer = 0;
        this.orderStatus = OrderStatus.OPEN;
        this.reportedIssueList = new ArrayList<>();
        this.conditionNoteList = new ArrayList<>();
        this.serviceWorkList = new ArrayList<>();
        this.usedMaterialsList = new ArrayList<>();
    }

    public ServiceOrder(Vehicle vehicle, String createdByUser, int odometer) {
        this.vehicle = vehicle;
        this.createdByUser = createdByUser;
        this.receivedAt = LocalDateTime.now();
        this.odometer = odometer;
        this.orderStatus = OrderStatus.OPEN;
        this.reportedIssueList = new ArrayList<>();
        this.conditionNoteList = new ArrayList<>();
        this.serviceWorkList = new ArrayList<>();
        this.usedMaterialsList = new ArrayList<>();
    }

    public UUID getUuid() {
        return uuid;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getCreatedByUser() {
        return createdByUser;
    }

    public LocalDateTime getReceivedAt() {
        return receivedAt;
    }

    public int getOdometer() {
        return odometer;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus){
        this.orderStatus = orderStatus;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public void setCompletedAt(LocalDateTime localDateTime){
        this.completedAt = localDateTime;
    }

    public List<ReportedIssue> getReportedIssueList() {
        return reportedIssueList;
    }

    public List<ConditionNote> getConditionNoteList() {
        return conditionNoteList;
    }

    public List<ServiceWork> getServiceWorkList() {
        return serviceWorkList;
    }

    public List<UsedMaterials> getUsedMaterialsList() {
        return usedMaterialsList;
    }

    public void addReportedIssue(ReportedIssue reportedIssue){
        reportedIssueList.add(reportedIssue);
    }

    public void addConditionNote(ConditionNote conditionNote){
        conditionNoteList.add(conditionNote);
    }

    public void addServiceWork(ServiceWork serviceWork){
        serviceWorkList.add(serviceWork);
    }

    public void addUsedMaterials(UsedMaterials usedMaterials){
        usedMaterialsList.add(usedMaterials);
    }
}
