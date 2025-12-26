package org.max2ba.dao;

import org.max2ba.entity.AppDocument;
import org.max2ba.entity.BinaryContent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BinaryContentDAO extends JpaRepository<BinaryContent, Long> {
}
