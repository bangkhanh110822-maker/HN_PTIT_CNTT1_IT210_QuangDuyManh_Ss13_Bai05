package com.example.bai05_ss13.repository;

import com.example.bai05_ss13.model.DonThuoc;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class DonThuocRepositoryImpl implements DonThuocRepository {

    private final SessionFactory sessionFactory;

    public DonThuocRepositoryImpl(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public List<DonThuoc> findAll() {
        String hql = "from DonThuoc d order by d.id desc";
        return getCurrentSession().createQuery(hql, DonThuoc.class).getResultList();
    }

    @Override
    public List<DonThuoc> findByMaBenhNhan(String maBenhNhan) {
        String hql = "from DonThuoc d where lower(d.maBenhNhan) like :keyword order by d.id desc";
        return getCurrentSession()
                .createQuery(hql, DonThuoc.class)
                .setParameter("keyword", "%" + maBenhNhan.toLowerCase() + "%")
                .getResultList();
    }

    @Override
    public Optional<DonThuoc> findById(Long id) {
        return Optional.ofNullable(getCurrentSession().get(DonThuoc.class, id));
    }

    @Override
    public Optional<DonThuoc> findByIdWithChiTiet(Long id) {
        String hql = "select distinct d from DonThuoc d left join fetch d.chiTietThuocs where d.id = :id";
        return getCurrentSession()
                .createQuery(hql, DonThuoc.class)
                .setParameter("id", id)
                .uniqueResultOptional();
    }

    @Override
    public void save(DonThuoc donThuoc) {
        getCurrentSession().persist(donThuoc);
    }

    @Override
    public void update(DonThuoc donThuoc) {
        getCurrentSession().merge(donThuoc);
    }

    @Override
    public void deleteById(Long id) {
        findById(id).ifPresent(getCurrentSession()::remove);
    }

    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
}

