package services;

import models.*;
import utils.*;
import java.util.*;

/**
 * Service for certificate management
 */
public class CertificateService {
    
    private Map<String, Certificate> certificates;
    private static final String CERTIFICATES_FILE = "certificates.dat";
    
    public CertificateService() {
        loadCertificates();
    }
    
    @SuppressWarnings("unchecked")
    private void loadCertificates() {
        Object loaded = FileManager.loadObject(CERTIFICATES_FILE);
        if (loaded instanceof Map) {
            certificates = (Map<String, Certificate>) loaded;
        } else {
            certificates = new HashMap<>();
        }
    }
    
    public void saveCertificates() {
        FileManager.saveObject(CERTIFICATES_FILE, certificates);
    }
    
    /**
     * Generate certificate for student upon course completion
     */
    public Certificate generateCertificate(String studentId, String courseId, double finalScore, String grade) {
        String certificateId = IDGenerator.generateCertificateId();
        Certificate cert = new Certificate(certificateId, studentId, courseId, finalScore, grade);
        certificates.put(certificateId, cert);
        saveCertificates();
        System.out.println("✓ Certificate generated! Certificate Number: " + cert.getCertificateNumber());
        return cert;
    }
    
    /**
     * Get certificate by ID
     */
    public Certificate getCertificateById(String certificateId) {
        return certificates.get(certificateId);
    }
    
    /**
     * Get certificate by certificate number
     */
    public Certificate getCertificateByCertificateNumber(String certNumber) {
        return certificates.values().stream()
                .filter(c -> c.getCertificateNumber().equals(certNumber))
                .findFirst()
                .orElse(null);
    }
    
    /**
     * Get all certificates for a student
     */
    public List<Certificate> getCertificatesByStudent(String studentId) {
        List<Certificate> studentCerts = new ArrayList<>();
        certificates.values().forEach(c -> {
            if (c.getStudentId().equals(studentId)) {
                studentCerts.add(c);
            }
        });
        return studentCerts;
    }
    
    /**
     * Get all certificates for a course
     */
    public List<Certificate> getCertificatesByCourse(String courseId) {
        List<Certificate> courseCerts = new ArrayList<>();
        certificates.values().forEach(c -> {
            if (c.getCourseId().equals(courseId)) {
                courseCerts.add(c);
            }
        });
        return courseCerts;
    }
    
    /**
     * Verify certificate validity
     */
    public boolean verifyCertificate(String certificateNumber) {
        Certificate cert = getCertificateByCertificateNumber(certificateNumber);
        if (cert == null) {
            System.out.println("✗ Certificate not found!");
            return false;
        }
        
        if (!cert.isValid()) {
            System.out.println("✗ Certificate is invalid!");
            return false;
        }
        
        if (cert.isExpired()) {
            System.out.println("✗ Certificate has expired!");
            return false;
        }
        
        System.out.println("✓ Certificate is valid!");
        return true;
    }
    
    /**
     * Revoke certificate
     */
    public void revokeCertificate(String certificateId) {
        Certificate cert = certificates.get(certificateId);
        if (cert != null) {
            cert.setValid(false);
            saveCertificates();
            System.out.println("✓ Certificate revoked!");
        }
    }
    
    /**
     * Get total certificates issued
     */
    public int getTotalCertificatesIssued() {
        return certificates.size();
    }
    
    /**
     * Get student grade based on score
     */
    public static String getGradeFromScore(double score) {
        if (score >= 90) return "A";
        if (score >= 80) return "B";
        if (score >= 70) return "C";
        if (score >= 60) return "D";
        return "FAIL";
    }
}
