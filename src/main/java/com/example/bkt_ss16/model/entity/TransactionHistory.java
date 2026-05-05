package com.example.bkt_ss16.model.entity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TransactionHistory {
    @Id
    private long id;
    private int amount;
   @ManyToOne
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;


}
