# -*- coding: utf-8 -*-

from odoo import models, fields, api


class tratamiento(models.Model):
    _name = 'hospital_veterinario.tratamiento'
    _description = 'hospital_veterinario.tratamiento'

    fecha_consulta = fields.Char()
    diagnostico = fields.Char()
    estado_facturacion = fields.Selection(selection=[('pendiente','Pendiente'),('facturado','Facturado'),('pagado','Pagado')])
    es_urgencia = fields.Boolean()
    monto_total_calculado = fields.Float()

    tratamiento_id = fields.Many2one(
        'hospital_veterinario.veterinario',
        'hospital_veterinario.mascota'
    )