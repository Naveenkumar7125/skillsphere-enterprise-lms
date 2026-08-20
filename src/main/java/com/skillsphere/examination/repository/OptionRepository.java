package com.skillsphere.examination.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skillsphere.examination.entity.Option;

public interface OptionRepository extends JpaRepository<Option, Long> {
	
	Optional<Option> findByIdAndQuestion_Id(Long optionId, Long questionId);
	List<Option> findByQuestion_Id(Long questionId);
}
