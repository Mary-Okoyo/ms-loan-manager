package com.example.uhai_pos_api.Modules.Sales.Model;


import com.example.uhai_pos_api.Modules.Account.Entity.AccountEntity;
import com.example.uhai_pos_api.Modules.Biller.Entity.BillerEntity;
import com.example.uhai_pos_api.Modules.PaymentMethod.Model.PaymentMethodModel;
import com.example.uhai_pos_api.Modules.PosSetting.Entity.PosSettingEntity;
import com.example.uhai_pos_api.Modules.RewardPointSetting.Entity.RewardPointSettingEntity;
import com.example.uhai_pos_api.Modules.Tax.Entity.TaxEntity;
import com.example.uhai_pos_api.Modules.Warehouse.Entity.WarehouseEntity;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InitialSalesModel {
    private List<InitialSalesCustomers> customers;

    private List<InitialSalesProducts> products;

    private List<WarehouseEntity> warehouses;

    private List<BillerEntity> billers;

    private List<TaxEntity> taxes;

    @JsonProperty("payment_methods")
    private List<PaymentMethodModel> paymentMethods;

    @JsonProperty("pos_settings")
    private PosSettingEntity posSetting;

    @JsonProperty("reward_settings")
    private RewardPointSettingEntity rewardPointSetting;

    @JsonProperty("default_accounts")
    private List<AccountEntity> defaultAccounts;

}
