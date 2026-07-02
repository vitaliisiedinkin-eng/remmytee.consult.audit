package remmytee.consult.audit.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import remmytee.consult.audit.data.model.ServiceModel
import java.time.LocalTime

class ServiceRepository {
    private val standardSlots = listOf(
        LocalTime.of(9, 30),
        LocalTime.of(11, 0),
        LocalTime.of(14, 0),
        LocalTime.of(16, 30),
    )

    private val services: List<ServiceModel> = listOf(
        ServiceModel(
            id = 1,
            name = "IT Strategy Roadmap",
            description = "Executive technology roadmap aligning platforms, budgets, vendors, and transformation milestones with commercial goals.",
            category = "IT Strategy",
            price = 950.0,
            durationMinutes = 90,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1620325867502-221cfb5faa5f?auto=format&fit=crop&w=1200&q=80",
            features = listOf("Current-state discovery", "Target architecture options", "Budget and risk model", "90-day execution plan"),
            portfolioTitle = "Manufacturing Group Digital Roadmap",
            portfolioSummary = "Created a two-year modernization plan that consolidated 18 legacy workflows into a measurable cloud migration program.",
            articleTitle = "How to Prioritize IT Investments in 2026",
            articleSummary = "A practical framework for ranking technology initiatives by resilience, revenue impact, and implementation risk.",
        ),
        ServiceModel(
            id = 2,
            name = "Cybersecurity Audit",
            description = "Security-first assessment covering identity, network exposure, cloud posture, incident readiness, and compliance gaps.",
            category = "Cybersecurity",
            price = 1250.0,
            durationMinutes = 120,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1510915228340-29c85a43dcfe?auto=format&fit=crop&w=1200&q=80",
            features = listOf("Threat surface review", "Policy and access audit", "Prioritized remediation register", "Board-ready risk brief"),
            portfolioTitle = "Fintech Security Baseline",
            portfolioSummary = "Reduced high-priority findings by 64% in eight weeks through identity hardening and monitoring improvements.",
            articleTitle = "What a Useful Cyber Audit Should Produce",
            articleSummary = "Clear remediation ownership, risk scoring, and board communication matter more than a long technical appendix.",
        ),
        ServiceModel(
            id = 3,
            name = "Cloud Migration Blueprint",
            description = "Migration planning for AWS, Azure, or Google Cloud with landing zone design, workload grouping, and cost guardrails.",
            category = "Cloud Solutions",
            price = 1100.0,
            durationMinutes = 90,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1667984390538-3dea7a3fe33d?auto=format&fit=crop&w=1200&q=80",
            features = listOf("Workload inventory", "Landing zone controls", "Migration wave plan", "FinOps recommendations"),
            portfolioTitle = "Retail Cloud Cost Reset",
            portfolioSummary = "Designed a cloud operating model that lowered recurring infrastructure spend while improving deployment reliability.",
            articleTitle = "Cloud Migration Without Cost Drift",
            articleSummary = "Governance, tagging, and early workload classification prevent expensive surprises after the first migration wave.",
        ),
        ServiceModel(
            id = 4,
            name = "Business Process Optimization",
            description = "Operational workflow audit that identifies automation opportunities, handoff friction, and measurable efficiency gains.",
            category = "Process Optimization",
            price = 760.0,
            durationMinutes = 75,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1674027001834-719c347d1eca?auto=format&fit=crop&w=1200&q=80",
            features = listOf("Workflow mapping", "Automation backlog", "SLA and KPI redesign", "Implementation playbook"),
            portfolioTitle = "Logistics Workflow Redesign",
            portfolioSummary = "Mapped dispatch and billing operations, then removed duplicated manual steps across four departments.",
            articleTitle = "Finding Automation Value Before Buying Tools",
            articleSummary = "Teams get better returns when they measure bottlenecks and exception paths before selecting workflow software.",
        ),
        ServiceModel(
            id = 5,
            name = "Data & Analytics Architecture",
            description = "Data platform assessment for governance, BI reporting, warehouse design, and advanced analytics readiness.",
            category = "Data Analytics",
            price = 980.0,
            durationMinutes = 90,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1666875753105-c63a6f3bdc86?auto=format&fit=crop&w=1200&q=80",
            features = listOf("Data maturity review", "BI model recommendations", "Governance framework", "Analytics roadmap"),
            portfolioTitle = "Healthcare BI Foundation",
            portfolioSummary = "Defined trusted reporting layers and stewardship roles for a multi-site healthcare operations team.",
            articleTitle = "Why Analytics Projects Stall",
            articleSummary = "Most reporting failures trace back to unclear data ownership, inconsistent definitions, and unmanaged source systems.",
        ),
        ServiceModel(
            id = 6,
            name = "AI Readiness Assessment",
            description = "Practical AI opportunity review covering data quality, workflow fit, governance, model risk, and pilot selection.",
            category = "Digital Transformation",
            price = 890.0,
            durationMinutes = 75,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1677442136019-21780ecad995?auto=format&fit=crop&w=1200&q=80",
            features = listOf("Use-case scoring", "Data readiness checks", "Governance requirements", "Pilot delivery plan"),
            portfolioTitle = "Service Desk AI Pilot",
            portfolioSummary = "Prioritized knowledge-base automation and human approval flows for a regulated support environment.",
            articleTitle = "Choosing the First AI Pilot",
            articleSummary = "Strong pilots are narrow, measurable, connected to clean data, and designed with human review from day one.",
        ),
        ServiceModel(
            id = 7,
            name = "Infrastructure Resilience Review",
            description = "Review of hosting, backup, recovery, monitoring, and support processes for critical business systems.",
            category = "Infrastructure",
            price = 840.0,
            durationMinutes = 90,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1536099629323-44806c1ea264?auto=format&fit=crop&w=1200&q=80",
            features = listOf("Availability review", "Backup and recovery checks", "Monitoring coverage", "Resilience scorecard"),
            portfolioTitle = "Professional Services DR Upgrade",
            portfolioSummary = "Introduced recovery objectives and monitoring changes that improved executive confidence in continuity planning.",
            articleTitle = "Resilience Is More Than Backups",
            articleSummary = "Recovery targets, testing cadence, and support escalation determine whether backup plans work under pressure.",
        ),
        ServiceModel(
            id = 8,
            name = "Vendor & SaaS Audit",
            description = "Portfolio audit of SaaS spend, contract overlap, license utilization, security obligations, and renewal risk.",
            category = "IT Strategy",
            price = 690.0,
            durationMinutes = 60,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1768839724256-28cd4a373209?auto=format&fit=crop&w=1200&q=80",
            features = listOf("License inventory", "Contract risk register", "Overlap analysis", "Renewal negotiation brief"),
            portfolioTitle = "SaaS Rationalization Program",
            portfolioSummary = "Identified redundant platforms and underused licenses across marketing, finance, and operations teams.",
            articleTitle = "The Hidden Risk in SaaS Sprawl",
            articleSummary = "Cost waste is only one issue; unmanaged SaaS also expands identity, data, and compliance exposure.",
        ),
        ServiceModel(
            id = 9,
            name = "Compliance Technology Review",
            description = "Assessment of technology controls supporting GDPR, ISO 27001, SOC 2 readiness, and internal governance obligations.",
            category = "Cybersecurity",
            price = 1180.0,
            durationMinutes = 120,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1587382850266-6af86dc344c1?auto=format&fit=crop&w=1200&q=80",
            features = listOf("Control mapping", "Evidence gap analysis", "Policy improvement plan", "Audit preparation checklist"),
            portfolioTitle = "SaaS Provider SOC 2 Preparation",
            portfolioSummary = "Mapped controls and evidence owners for a B2B platform preparing for its first formal audit cycle.",
            articleTitle = "Preparing Evidence Before Audit Season",
            articleSummary = "Strong evidence routines reduce audit stress and make technology governance easier to sustain.",
        ),
        ServiceModel(
            id = 10,
            name = "Solution Preview Workshop",
            description = "Collaborative session to evaluate a proposed digital product, integration, or platform decision before investment.",
            category = "Digital Transformation",
            price = 620.0,
            durationMinutes = 60,
            availableTime = standardSlots,
            imageUrl = "https://images.unsplash.com/photo-1576595580361-90a855b84b20?auto=format&fit=crop&w=1200&q=80",
            features = listOf("Stakeholder workshop", "Architecture sketch", "Decision criteria", "Next-step estimate"),
            portfolioTitle = "Insurance Portal Discovery",
            portfolioSummary = "Validated integration constraints and delivery options before the client committed to a customer portal build.",
            articleTitle = "How to De-risk a Platform Decision",
            articleSummary = "A short preview workshop can expose integration, ownership, and support issues before contracts are signed.",
        ),
    )

    fun observeAll(): Flow<List<ServiceModel>> {
        return flowOf(services)
    }

    fun observeById(id: Int): Flow<ServiceModel?> {
        val service = services.firstOrNull { service -> service.id == id }
        return flowOf(service)
    }

    fun getById(id: Int): ServiceModel? {
        return services.firstOrNull { service -> service.id == id }
    }
}
