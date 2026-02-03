CREATE TABLE offer_payment_conditions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    offer_id VARCHAR(64) NOT NULL,
    payment_mode VARCHAR(20) NOT NULL,
    condition_type VARCHAR(50) NOT NULL,
        condition_value CLOB NOT NULL,
         created_by VARCHAR(128),
             updated_by VARCHAR(128)
        );


        CREATE TABLE offer_rules (
            id BIGINT AUTO_INCREMENT PRIMARY KEY,
            offer_id VARCHAR(64) NOT NULL,
             rule_type VARCHAR(50) NOT NULL,
                status VARCHAR(20) NOT NULL,

                rule_value CLOB NOT NULL,
                start_time TIMESTAMP,
                    end_time TIMESTAMP,

                     created_by VARCHAR(128),
                         updated_by VARCHAR(128)
                    );



                    CREATE TABLE offer_draft (
                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                        offer_id VARCHAR(64) ,
                        merchant_id VARCHAR(64) NOT NULL,
                        offer_type VARCHAR(32) NOT NULL,        -- e.g., 'PROMO', 'INSTANT_DISCOUNT'
                        status VARCHAR(32) NOT NULL,
                        metadata VARCHAR(1024) NOT NULL ,   -- all sections stored here as JSON
                              created_by VARCHAR(128),
                            updated_by VARCHAR(128)
                        );