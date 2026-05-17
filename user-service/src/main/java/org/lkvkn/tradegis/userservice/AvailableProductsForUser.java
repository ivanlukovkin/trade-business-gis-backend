package org.lkvkn.tradegis.userservice;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "available_product_for_user")
public class AvailableProductsForUser {

    @EmbeddedId
    private Key key;

    @Getter
    @Setter
    @Embeddable
    public static class Key {
        @Column(name = "user_id")
        Long userId;

        @Column(name = "product_id")
        Long productId;
    }
}
