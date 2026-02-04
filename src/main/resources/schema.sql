CREATE TABLE offer_payment_conditions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    offer_id VARCHAR(64) NOT NULL,
    payment_mode VARCHAR(20) NOT NULL,
    condition_type VARCHAR(50) NOT NULL,
        condition_value TEXT NOT NULL,
         created_by VARCHAR(128),
             updated_by VARCHAR(128)
        );


        CREATE TABLE offer_rules (
            id BIGINT AUTO_INCREMENT PRIMARY KEY,
            offer_id VARCHAR(64) NOT NULL,
             rule_type VARCHAR(50) NOT NULL,
                status VARCHAR(20) NOT NULL,

                rule_value TEXT NOT NULL,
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

                        CREATE TABLE offer_media_assets (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            media_id VARCHAR(64) NOT NULL UNIQUE,
                            entity_code VARCHAR(64) NOT NULL,
                            media_type VARCHAR(20) NOT NULL,
                                media_url VARCHAR(512) NOT NULL,
                                status VARCHAR(20) NOT NULL,
                              metadata TEXT,
                                 created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                 updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
                                 created_by VARCHAR(128),
                                 updated_by VARCHAR(128)   );