package services;

import jakarta.persistence.EntityManager;

import utils.DBUtil;

//DB接続にかかわる共通処理を行うクラス

public class ServiceBase {
    
//    EntityManagerインスタンス
    
    protected EntityManager em = DBUtil.createEntityManager();
    
    public void close() {
        if (em.isOpen()) {
            em.close();
        }
    }
}