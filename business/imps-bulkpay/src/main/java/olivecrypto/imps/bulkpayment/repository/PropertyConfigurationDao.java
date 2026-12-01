package olivecrypto.imps.bulkpayment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import olivecrypto.imps.bulkpayment.model.SysConfig;


public interface PropertyConfigurationDao extends JpaRepository<SysConfig, Long>{

	public abstract SysConfig findByGroupAndPropertyName(String group,String propertyName);

}